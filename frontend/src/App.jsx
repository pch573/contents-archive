import React from 'react';
import MainPage from './pages/MainPage';

function App() {
  return (
    <div className="bg-gray-100 min-h-screen text-gray-800">
      <div className="container mx-auto p-4 md:p-8">
        <header className="mb-8">
          <h1 className="text-4xl font-bold text-gray-900">나만의 콘텐츠 아카이브</h1>
        </header>
        <main>
          <MainPage />
        </main>
      </div>
    </div>
  );
}

export default App;
