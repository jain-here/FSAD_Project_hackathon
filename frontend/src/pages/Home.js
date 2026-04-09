import React, { useEffect, useState } from 'react';
import GigCard from '../components/GigCard';
import { gigAPI } from '../services/api';

export default function Home() {
  const [gigs, setGigs] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [filter, setFilter] = useState('ALL');

  useEffect(() => {
    fetchGigs();
  }, [filter]);

  const fetchGigs = async () => {
    setLoading(true);
    setError('');
    try {
      let response;
      if (filter === 'TRENDING') {
        response = await gigAPI.getTrendingGigs();
      } else if (filter === 'CONFIRMED') {
        response = await gigAPI.getGigsByStatus('CONFIRMED');
      } else if (filter === 'PENDING') {
        response = await gigAPI.getGigsByStatus('PENDING');
      } else {
        response = await gigAPI.getAllGigs();
      }
      setGigs(Array.isArray(response.data) ? response.data : []);
    } catch (err) {
      setError('Failed to load gigs');
      setGigs([]);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="min-h-screen bg-gray-50">
      {/* Hero Section */}
      <div className="bg-gradient-to-r from-blue-600 to-indigo-600 text-white py-12">
        <div className="max-w-6xl mx-auto px-4">
          <h1 className="text-4xl font-bold mb-2">🎵 Fan-Powered Crowdsourcer</h1>
          <p className="text-lg text-blue-100">
            Help indie artists fund their gigs through fan pledges
          </p>
        </div>
      </div>

      {/* Filters */}
      <div className="max-w-6xl mx-auto px-4 py-6">
        <div className="flex gap-2 mb-6 flex-wrap">
          {['ALL', 'TRENDING', 'PENDING', 'CONFIRMED'].map((f) => (
            <button
              key={f}
              onClick={() => setFilter(f)}
              className={`px-4 py-2 rounded-lg font-semibold transition ${
                filter === f
                  ? 'bg-blue-600 text-white'
                  : 'bg-white text-gray-700 border border-gray-300 hover:border-blue-600'
              }`}
            >
              {f === 'ALL' ? 'All Gigs' : f === 'TRENDING' ? '🔥 Trending' : f}
            </button>
          ))}
        </div>

        {error && (
          <div className="bg-red-100 border border-red-400 text-red-800 px-4 py-3 rounded mb-4">
            {error}
          </div>
        )}

        {loading ? (
          <div className="text-center py-12 text-gray-600">Loading gigs...</div>
        ) : gigs.length === 0 ? (
          <div className="text-center py-12 text-gray-600">
            <p className="text-lg">No gigs found with this filter.</p>
            <p className="text-sm mt-2">Try creating a new gig!</p>
          </div>
        ) : (
          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
            {gigs.map((gig) => (
              <GigCard key={gig.id} gig={gig} />
            ))}
          </div>
        )}
      </div>
    </div>
  );
}
