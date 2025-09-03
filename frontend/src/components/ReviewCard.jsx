import React from 'react';

// props로 review 데이터와 onClick 함수를 받습니다.
function ReviewCard({ review, onClick }) {
    const content = review.content || {};

    return (
        // Tailwind CSS 클래스를 사용하여 스타일링합니다.
        <div
            className="bg-white rounded-lg shadow-md p-4 w-52 m-2 cursor-pointer transition-transform transform hover:scale-105 hover:shadow-xl"
            onClick={() => onClick(review)} // 카드를 클릭하면 onClick 함수를 실행합니다.
        >
            <img
                src={content.posterUrl || 'https://placehold.co/200x300/e2e8f0/334155?text=No+Image'}
                alt={content.title}
                className="w-full h-auto rounded-md"
            />
            <h3 className="text-lg font-bold mt-2 truncate">{content.title || '제목 없음'}</h3>
            <p className="text-sm text-yellow-500 mt-1">⭐ {review.rating.toFixed(1)}</p>
            <p className="text-md text-gray-700 mt-1 truncate">{review.reviewTitle}</p>
        </div>
    );
}

export default ReviewCard;