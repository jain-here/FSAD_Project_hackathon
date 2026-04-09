import React, { useState } from 'react';
import { gigAPI, artistAPI } from '../services/api';

export default function ArtistDashboard() {
  const [artistId, setArtistId] = useState('');
  const [formData, setFormData] = useState({
    title: '',
    venue: '',
    location: '',
    fundingGoal: '',
    gigDate: '',
    description: '',
  });
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');
  const [success, setSuccess] = useState('');

  const handleInputChange = (e) => {
    const { name, value } = e.target;
    setFormData((prev) => ({
      ...prev,
      [name]: value,
    }));
  };

  const handleCreateGig = async (e) => {
    e.preventDefault();
    if (!artistId || !formData.title || !formData.fundingGoal || !formData.gigDate) {
      setError('Please fill in all required fields');
      return;
    }

    setLoading(true);
    setError('');
    setSuccess('');

    try {
      await gigAPI.createGig({
        artistId: parseInt(artistId),
        title: formData.title,
        venue: formData.venue,
        location: formData.location || 'TBA',
        fundingGoal: parseFloat(formData.fundingGoal),
        gigDate: formData.gigDate,
        description: formData.description,
        status: 'PENDING',
      });

      setSuccess('✓ Gig created successfully!');
      setFormData({
        title: '',
        venue: '',
        location: '',
        fundingGoal: '',
        gigDate: '',
        description: '',
      });
    } catch (err) {
      setError(err.response?.data?.message || 'Failed to create gig. Try again!');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="min-h-screen bg-gray-50">
      {/* Header */}
      <div className="bg-gradient-to-r from-purple-600 to-pink-600 text-white py-8">
        <div className="max-w-6xl mx-auto px-4">
          <h1 className="text-4xl font-bold mb-2">🎤 Artist Dashboard</h1>
          <p className="text-lg text-purple-100">
            Create and manage your gig campaigns
          </p>
        </div>
      </div>

      {/* Content */}
      <div className="max-w-2xl mx-auto px-4 py-8">
        <div className="bg-white rounded-lg shadow-md p-8">
          <h2 className="text-2xl font-bold text-gray-900 mb-6">Create New Gig</h2>

          {error && (
            <div className="bg-red-100 border border-red-400 text-red-800 px-4 py-3 rounded mb-4">
              {error}
            </div>
          )}

          {success && (
            <div className="bg-green-100 border border-green-400 text-green-800 px-4 py-3 rounded mb-4">
              {success}
            </div>
          )}

          <form onSubmit={handleCreateGig}>
            {/* Artist ID */}
            <div className="mb-6">
              <label className="block text-gray-700 font-semibold mb-2">Your Artist ID *</label>
              <input
                type="number"
                value={artistId}
                onChange={(e) => setArtistId(e.target.value)}
                placeholder="Enter your artist ID (try 1)"
                disabled={loading}
                className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:outline-none focus:border-purple-500 disabled:bg-gray-100"
              />
              <p className="text-xs text-gray-500 mt-1">
                Don't have an ID? Register as an artist first.
              </p>
            </div>

            {/* Gig Title */}
            <div className="mb-6">
              <label className="block text-gray-700 font-semibold mb-2">Gig Title *</label>
              <input
                type="text"
                name="title"
                value={formData.title}
                onChange={handleInputChange}
                placeholder="e.g., Summer Concert 2026"
                disabled={loading}
                className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:outline-none focus:border-purple-500 disabled:bg-gray-100"
              />
            </div>

            {/* Venue & Location */}
            <div className="grid grid-cols-2 gap-4 mb-6">
              <div>
                <label className="block text-gray-700 font-semibold mb-2">Venue</label>
                <input
                  type="text"
                  name="venue"
                  value={formData.venue}
                  onChange={handleInputChange}
                  placeholder="e.g., Madison Square Garden"
                  disabled={loading}
                  className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:outline-none focus:border-purple-500 disabled:bg-gray-100"
                />
              </div>
              <div>
                <label className="block text-gray-700 font-semibold mb-2">City</label>
                <input
                  type="text"
                  name="location"
                  value={formData.location}
                  onChange={handleInputChange}
                  placeholder="e.g., New York"
                  disabled={loading}
                  className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:outline-none focus:border-purple-500 disabled:bg-gray-100"
                />
              </div>
            </div>

            {/* Funding Goal & Date */}
            <div className="grid grid-cols-2 gap-4 mb-6">
              <div>
                <label className="block text-gray-700 font-semibold mb-2">Funding Goal ($) *</label>
                <input
                  type="number"
                  step="100"
                  name="fundingGoal"
                  value={formData.fundingGoal}
                  onChange={handleInputChange}
                  placeholder="e.g., 5000"
                  disabled={loading}
                  className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:outline-none focus:border-purple-500 disabled:bg-gray-100"
                />
              </div>
              <div>
                <label className="block text-gray-700 font-semibold mb-2">Gig Date *</label>
                <input
                  type="datetime-local"
                  name="gigDate"
                  value={formData.gigDate}
                  onChange={handleInputChange}
                  disabled={loading}
                  className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:outline-none focus:border-purple-500 disabled:bg-gray-100"
                />
              </div>
            </div>

            {/* Description */}
            <div className="mb-6">
              <label className="block text-gray-700 font-semibold mb-2">Description</label>
              <textarea
                name="description"
                value={formData.description}
                onChange={handleInputChange}
                placeholder="Tell fans about your gig..."
                rows="4"
                disabled={loading}
                className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:outline-none focus:border-purple-500 disabled:bg-gray-100"
              />
            </div>

            {/* Submit Button */}
            <button
              type="submit"
              disabled={loading}
              className="w-full bg-purple-600 text-white font-bold py-3 rounded-lg hover:bg-purple-700 transition disabled:bg-gray-400 disabled:cursor-not-allowed"
            >
              {loading ? 'Creating Gig...' : 'Create Gig'}
            </button>
          </form>
        </div>
      </div>
    </div>
  );
}
