import React, { useState } from 'react';
import apiClient from '../api/apiClient';

// 부모에게 저장 성공을 알리기 위한 props 추가 (onSaveSuccess)
function ReviewModal({ isOpen, onClose, onSaveSuccess }) {
    // --- State Declarations ---
    const [searchTerm, setSearchTerm] = useState('');
    const [searchResults, setSearchResults] = useState([]);
    const [isSearching, setIsSearching] = useState(false);
    const [error, setError] = useState(null);
    const [selectedContent, setSelectedContent] = useState(null);
    const [isManualEntry, setIsManualEntry] = useState(false); // 👈 [추가] 직접 입력 모드 상태
    const [formData, setFormData] = useState({
        reviewTitle: '',
        reviewText: '',
        rating: 0,
        isSpoiler: false,
        isPublic: true,
    });

    // --- Event Handlers ---
    const handleChange = (e) => {
        const { name, value, type, checked } = e.target;
        setFormData(prev => ({
            ...prev,
            [name]: type === 'checkbox' ? checked : value,
        }));
    };

    const handleSubmit = async (e) => { // async 키워드 추가 
        e.preventDefault();

        // 1. FormData 객체를 생성합니다. 앞으로 모든 데이터는 여기에 담습니다.
        const formData = new FormData();
        let contentData; // 콘텐츠 정보를 담을 변수

        // reviewFormData state에 있는 값들을 사용합니다.
        const reviewFormData = {
            reviewTitle: formData.reviewTitle,
            reviewText: formData.reviewText,
            rating: Number(formData.rating),
            isSpoiler: formData.isSpoiler,
            isPublic: formData.isPublic,
        };

        if (isManualEntry) {
            // --- [CASE 1] 직접 입력 모드일 경우 ---
            const formElements = e.target.elements;
            const imageFile = formElements.manualPoster.files[0];
            // 이미지 파일이 있으면 FormData에 추가
            if (imageFile) {
                finalFormData.append('imageFile', imageFile);
            }

            // 콘텐츠 정보를 구성
            contentData = {
                tmdbId: null,
                title: formElements.manualTitle.value,
                releaseDate: formElements.manualReleaseYear.value ? `${formElements.manualReleaseYear.value}-01-01` : null,
                type: 'movie',
                posterUrl: null,
                isAdult: false,
            };

        } else if (selectedContent) {
            // --- [CASE 2] 콘텐츠를 선택했을 경우 ---
            contentData = {
                tmdbId: selectedContent.id,
                type: 'movie',
                title: selectedContent.title,
                posterUrl: selectedContent.poster_path,
                releaseDate: selectedContent.release_date,
                isAdult: selectedContent.adult,
            };
        } else {
            // 예외 처리: 저장할 콘텐츠 정보가 없는 경우
            alert("오류: 리뷰를 작성할 콘텐츠 정보가 없습니다.");
            return;
        }

        // 2. 콘텐츠 정보와 리뷰 정보를 합쳐 하나의 DTO 객체로 만듭니다.
        const requestDto = { ...contentData, ...reviewFormData };

        // 3. 만들어진 DTO 객체를 'requestDto'라는 이름으로 FormData에 추가합니다.
        // (Blob을 사용해 JSON 형식의 데이터임을 명시합니다)
        finalFormData.append('requestDto', new Blob([JSON.stringify(requestDto)], { type: "application/json" }));

        // 4. API를 호출합니다. Body에는 최종적으로 만들어진 finalFormData를 전달합니다.
        try {
            await apiClient.post('/api/reviews', finalFormData, {
                headers: {
                    'Content-Type': 'multipart/form-data', // Axios가 자동으로 설정하지만, 명시적으로 둘 수도 있습니다.
                },
            });

            alert('리뷰가 성공적으로 저장되었습니다!');
            if (onSaveSuccess) {
                onSaveSuccess();
            }
            onClose();

        } catch (err) {
            alert('리뷰 저장에 실패했습니다. 다시 시도해주세요.');
            console.error("리뷰 저장 실패:", err);
        }
    };

    const handleSearch = async (e) => {
        e.preventDefault();
        if (!searchTerm.trim()) return;

        setIsSearching(true);
        setError(null);
        setSearchResults([]);

        try {
            const response = await apiClient.get('/api/contents/search', {
                params: { query: searchTerm },
            });
            setSearchResults(response.data);
        } catch (err) {
            setError('콘텐츠 검색에 실패했습니다. 다시 시도해주세요.');
            console.error(err);
        } finally {
            setIsSearching(false);
        }
    };

    const handleContentSelect = (content) => {
        setSelectedContent(content);
    };

    const handleBackToSearch = () => {
        setSelectedContent(null);
        setSearchResults([]);
        setSearchTerm('');
    };

    if (!isOpen) {
        return null;
    }

    // --- JSX Render ---
    return (
        <div className="modal-overlay" onClick={onClose}>
            <div className="modal-content" onClick={(e) => e.stopPropagation()}>
                <div className="modal-header">
                    <h2>{selectedContent ? '리뷰 작성' : '새 리뷰 작성'}</h2>
                    <button onClick={onClose} className="close-btn">&times;</button>
                </div>
                <div className="modal-body">
                    {selectedContent || isManualEntry ? (
                        // (A) 콘텐츠가 선택된 경우: 리뷰 작성 폼 (이 부분은 올바르게 작성하셨습니다)
                        <form onSubmit={handleSubmit} className="review-form">
                            {isManualEntry && (
                                // 👇 --- [추가] ---
                                // 직접 입력 모드일 때만 보이는 콘텐츠 정보 입력란
                                <div className="manual-content-form">
                                    <h3>콘텐츠 정보 직접 입력</h3>
                                    {/* ... 제목, 개봉 연도 ... */}
                                    <div className="form-group">
                                        <label htmlFor="manualPoster">포스터 이미지</label>
                                        <input type="file" id="manualPoster" name="imageFile" accept="image/*" />
                                    </div>
                                    <div className="form-group">
                                        <label htmlFor="manualTitle">콘텐츠 제목</label>
                                        <input type="text" id="manualTitle" name="title" required />
                                    </div>
                                    <div className="form-group">
                                        <label htmlFor="manualReleaseYear">개봉 연도</label>
                                        <input type="number" id="manualReleaseYear" name="releaseYear" />
                                    </div>
                                    <hr />
                                </div>
                            )}
                            {selectedContent && (
                            <div className="selected-content-info">
                                <h3>{selectedContent.title}({selectedContent.release_date?.substring(0, 4)})</h3>
                                <button type="button" onClick={handleBackToSearch} className="back-btn">다시 검색</button>
                            </div>
                            )}
                            {/* ... form groups ... */}
                            <div className="form-group">
                                <label htmlFor="reviewTitle">리뷰 제목</label>
                                <input type="text" id="reviewTitle" name="reviewTitle" value={formData.reviewTitle} onChange={handleChange} required />
                            </div>
                            <div className="form-group">
                                <label htmlFor="reviewText">리뷰 내용</label>
                                <textarea id="reviewText" name="reviewText" rows="5" value={formData.reviewText} onChange={handleChange} required ></textarea>
                            </div>
                            <div className="form-group">
                                <label htmlFor="rating">평점 (0.5 ~ 5)</label>
                                <input type="number" id="rating" name="rating" min="0.5" max="5" step="0.5" value={formData.rating} onChange={handleChange} required />
                            </div>
                            <div className="form-group-inline">
                                <label><input type="checkbox" name="isSpoiler" checked={formData.isSpoiler} onChange={handleChange} /> 스포일러 포함</label>
                                <label><input type="checkbox" name="isPublic" checked={formData.isPublic} onChange={handleChange} /> 리뷰 공개</label>
                            </div>
                            <div className="form-actions">
                                <button type="submit" className="submit-btn">저장하기</button>
                            </div>
                        </form>
                    ) : (
                        // (B) 콘텐츠가 선택되지 않은 경우: 검색 화면
                        // --- 수정: 이 부분을 원래대로 복원했습니다 ---
                        <>
                            <form onSubmit={handleSearch} className="search-form">
                                <input
                                    type="text"
                                    className="search-input"
                                    placeholder="영화, 드라마 제목을 검색하세요"
                                    value={searchTerm}
                                    onChange={(e) => setSearchTerm(e.target.value)}
                                />
                                <button type="submit" className="search-btn" disabled={isSearching}>
                                    {isSearching ? '검색중...' : '검색'}
                                </button>
                            </form>

                            <div className="search-results">
                                {error && <p className="error-message">{error}</p>}
                                {searchResults.length > 0 && (
                                    <ul className="results-list">
                                        {searchResults.map((content) => (
                                            <li key={content.id} className="result-item" onClick={() => handleContentSelect(content)}>
                                                <strong>{content.title}</strong> ({content.releaseYear})
                                            </li>
                                        ))}
                                    </ul>
                                )}
                                
                                    {/* 검색 결과가 없고, 검색어가 있으며, 로딩중이 아닐 때 */}
                                    {!isSearching && searchResults.length === 0 && searchTerm && (
                                        <div className="no-results">
                                            <p>"<strong>{searchTerm}</strong>"에 대한 검색 결과가 없습니다.</p>
                                            <button
                                                type="button"
                                                onClick={() => setIsManualEntry(true)}
                                                className="manual-entry-btn"
                                            >
                                                찾는 콘텐츠가 없나요? 직접 입력하기
                                            </button>
                                        </div>
                                    )}
                            </div>
                        </>
                    )}
                </div>
            </div>
        </div>
    );
}

export default ReviewModal;