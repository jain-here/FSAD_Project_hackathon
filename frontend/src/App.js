import React from 'react';
import { BrowserRouter as Router, Routes, Route, Link } from 'react-router-dom';
import Home from './pages/Home';
import GigDetail from './pages/GigDetail';
import ArtistDashboard from './pages/ArtistDashboard';
import Analytics from './pages/Analytics';

function App() {
  return (
    <Router>
      <div className="flex flex-col min-h-screen bg-gray-50">
        {/* Navigation */}
        <nav className="bg-white border-b border-gray-200 shadow-sm sticky top-0 z-50">
          <div className="max-w-6xl mx-auto px-4 py-4 flex justify-between items-center">
            <Link to="/" className="text-2xl font-bold text-blue-600 hover:text-blue-700">
              🎵 FundGigs
            </Link>

            <div className="flex gap-4 items-center">
              <Link
                to="/"
                className="text-gray-700 hover:text-blue-600 font-semibold transition"
              >
                Browse Gigs
              </Link>
              <Link
                to="/artist"
                className="text-gray-700 hover:text-blue-600 font-semibold transition"
              >
                Create Gig
              </Link>
              <Link
                to="/analytics"
                className="text-gray-700 hover:text-blue-600 font-semibold transition"
              >
                Analytics
              </Link>
            </div>
          </div>
        </nav>

        {/* Main Content */}
        <main className="flex-grow">
          <Routes>
            <Route path="/" element={<Home />} />
            <Route path="/gig/:id" element={<GigDetail />} />
            <Route path="/artist" element={<ArtistDashboard />} />
            <Route path="/analytics" element={<Analytics />} />
          </Routes>
        </main>

        {/* Footer */}
        <footer className="bg-gray-900 text-white py-8 mt-12">
          <div className="max-w-6xl mx-auto px-4 text-center">
            <p className="text-gray-400">
              © 2026 Fan-Powered Crowdsourcer • Helping indie artists reach their goals
            </p>
          </div>
        </footer>
      </div>
    </Router>
  );
}

export default App;
