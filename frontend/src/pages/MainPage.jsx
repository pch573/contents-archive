import React, { useState, useEffect } from 'react';
import apiClient from '../api/apiClient'; // 우리가 만든 API 클라이언트(무전기)를 불러옵니다.
import ReviewCard from '../components/ReviewCard'; // 방금 만든 리뷰 카드 부품을 불러옵니다.
import ReviewModal from '../components/ReviewModal';
import '../components/ReviewModal.css'; // CSS 파일 경로도 함께 수정해주세요.

function MainPage() {
    // 컴포넌트의 상태를 관리하기 위한 useState 훅
    const [reviews, setReviews] = useState([]); // 리뷰 목록을 저장할 상태
    const [loading, setLoading] = useState(true); // 로딩 중인지 여부를 저장할 상태
    const [error, setError] = useState(null);     // 오류 메시지를 저장할 상태

    // --- 모달 상태 관리 (상세 보기용)---
    const [selectedReview, setSelectedReview] = useState(null); // 선택된 리뷰를 저장할 상태

    // +++ 새로운 모달 상태 관리 (새 리뷰 작성용) +++
    const [isNewReviewModalOpen, setIsNewReviewModalOpen] = useState(false);

    // 컴포넌트가 처음 화면에 렌더링될 때 딱 한 번만 실행될 코드를 정의하는 useEffect 훅
    useEffect(() => {
        // API를 호출하여 내 리뷰 목록을 가져오는 비동기 함수
        const fetchMyReviews = async () => {
            try {
                // apiClient를 이용해 백엔드에 GET 요청을 보냅니다.
                const response = await apiClient.get('/api/reviews/me');
                setReviews(response.data); // 성공 시, 받아온 데이터로 reviews 상태를 업데이트합니다.
            } catch (err) {
                setError('리뷰를 불러오는 데 실패했습니다.'); // 실패 시, 에러 상태를 업데이트합니다.
                console.error(err);
            } finally {
                setLoading(false); // 성공하든 실패하든, 로딩 상태를 false로 변경합니다.
            }
        };

        fetchMyReviews(); // 위에서 정의한 함수를 실행합니다.
    }, []); // 빈 배열([])은 이 useEffect가 처음 한 번만 실행되도록 보장합니다.

    // --- 기존 상세 보기 모달 함수들 (변경 없음) ---
    // 카드 클릭 시 호출될 함수
    const handleCardClick = (review) => {
        setSelectedReview(review);
    };

    // 모달 닫기 시 호출될 함수
    const handleCloseModal = () => {
        setSelectedReview(null);
    };

    // +++ 새 리뷰 작성 모달을 위한 함수들 +++
    const handleOpenNewReviewModal = () => {
        setIsNewReviewModalOpen(true);
    };
    const handleCloseNewReviewModal = () => {
        setIsNewReviewModalOpen(false);
    };

    // 리뷰 저장 성공 시 호출될 함수
    const handleSaveSuccess = () => {
        setIsNewReviewModalOpen(false); // 모달을 닫고
        fetchMyReviews(); // 리뷰 목록을 다시 불러옵니다.
    };

    if (loading) return <div className="text-center mt-10">로딩 중...</div>;
    if (error) return <div className="text-center mt-10 text-red-500">{error}</div>;

    return (
        <div>
            <div className="flex justify-between items-center mb-4">
                <h2 className="text-2xl font-bold">내가 작성한 리뷰 목록</h2>
                <button
                    onClick={handleOpenNewReviewModal} // onClick 이벤트 핸들러 추가
                    className="bg-blue-500 hover:bg-blue-700 text-white font-bold py-2 px-4 rounded"
                >
                    + 새 리뷰 작성
                </button>
            </div>
            <div className="flex flex-wrap -m-2">
                {reviews.map(review => (
                    <ReviewCard key={review.id} review={review} onClick={handleCardClick} />
                ))}
            </div>

            {/* --- 상세 리뷰 모달 --- */}
            {selectedReview && (
                <div
                    className="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50"
                    onClick={handleCloseModal} // 배경 클릭 시 모달 닫기
                >
                    <div
                        className="bg-white rounded-lg shadow-2xl p-8 max-w-lg w-full relative"
                        onClick={(e) => e.stopPropagation()} // 모달 내부 클릭 시 닫히지 않도록 이벤트 전파 중단
                    >
                        <button
                            onClick={handleCloseModal}
                            className="absolute top-4 right-4 text-gray-500 hover:text-gray-800 text-2xl"
                        >&times;</button>
                        <h2 className="text-3xl font-bold mb-2">{selectedReview.content.title}</h2>
                        <p className="text-lg text-yellow-500 mb-4">⭐ {selectedReview.rating.toFixed(1)}</p>
                        <h3 className="text-xl font-semibold mb-2">{selectedReview.reviewTitle}</h3>
                        <p className="text-gray-700 whitespace-pre-wrap">{selectedReview.reviewText}</p>
                    </div>
                </div>
            )}


            {/* +++ 새로 추가될 '새 리뷰 작성' 모달 +++ */}
            <ReviewModal 
                isOpen={isNewReviewModalOpen} 
                onClose={handleCloseNewReviewModal}
                onSaveSuccess={handleSaveSuccess} // prop 전달
            />
        </div>
    );
}

export default MainPage;