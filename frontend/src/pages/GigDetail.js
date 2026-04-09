import React, { useEffect, useState } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import ProgressBar from '../components/ProgressBar';
import PledgeForm from '../components/PledgeForm';
import { gigAPI, pledgeAPI } from '../services/api';

export default function GigDetail() {
  const { id } = useParams();
  const navigate = useNavigate();
  const [gig, setGig] = useState(null);
  const [pledges, setPledges] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [confirming, setConfirming] = useState(false);

  useEffect(() => {
    fetchGigDetails();
  }, [id]);

  const fetchGigDetails = async () => {
    setLoading(true);
    setError('');
    try {
      const gigResponse = await gigAPI.getGigById(id);
      setGig(gigResponse.data);

      try {
        const pledgesResponse = await pledgeAPI.getPledgesByGig(id);
        setPledges(Array.isArray(pledgesResponse.data) ? pledgesResponse.data : []);
      } catch (e) {
        setPledges([]);
      }
    } catch (err) {
      setError('Failed to load gig details');
    } finally {
      setLoading(false);
    }
  };

  const handleDeletePledge = async (pledgeId) => {
    if (window.confirm('Cancel this pledge?')) {
      try {
        await pledgeAPI.deletePledge(pledgeId);
        setPledges(pledges.filter((p) => p.id !== pledgeId));
        fetchGigDetails(); // Refresh gig to update amount
      } catch (err) {
        alert('Failed to delete pledge');
      }
    }
  };

  const handleConfirmGig = async () => {
    if (window.confirm('Mark this gig as CONFIRMED?')) {
      setConfirming(true);
      try {
        await gigAPI.confirmGig(id);
        fetchGigDetails(); // Refresh
        alert('✓ Gig confirmed!');
      } catch (err) {
        alert('Failed to confirm gig');
      } finally {
        setConfirming(false);
      }
    }
  };

  const formatDate = (dateString) => {
    let date;
    // Handle array format [2024, 6, 15]
    if (Array.isArray(dateString)) {
      date = new Date(dateString[0], dateString[1] - 1, dateString[2]);
    } else {
      date = new Date(dateString);
    }
    return date.toLocaleDateString('en-US', {
      weekday: 'long',
      month: 'long',
      day: 'numeric',
      year: 'numeric',
    });
  };

  if (loading) {
    return (
      <div className="min-h-screen bg-gray-50 flex items-center justify-center">
        <div className="text-gray-600 text-lg">Loading gig details...</div>
      </div>
    );
  }

  if (error || !gig) {
    return (
      <div className="min-h-screen bg-gray-50 flex items-center justify-center">
        <div className="text-center">
          <div className="text-red-600 mb-4">{error || 'Gig not found'}</div>
          <button
            onClick={() => navigate('/')}
            className="px-4 py-2 bg-blue-600 text-white rounded-lg hover:bg-blue-700"
          >
            ← Back to Gigs
          </button>
        </div>
      </div>
    );
  }

  return (
    <div className="min-h-screen bg-gray-50">
      {/* Header */}
      <div className="bg-gradient-to-r from-blue-600 to-indigo-600 text-white py-8">
        <div className="max-w-6xl mx-auto px-4">
          <button
            onClick={() => navigate('/')}
            className="text-blue-100 hover:text-white mb-4 text-sm font-semibold"
          >
            ← Back to Gigs
          </button>
          <h1 className="text-4xl font-bold mb-2">{gig.title}</h1>
          <p className="text-blue-100 text-lg">by {gig.artistName || 'Unknown Artist'}</p>
        </div>
      </div>

      {/* Content */}
      <div className="max-w-6xl mx-auto px-4 py-8">
        <div className="grid grid-cols-1 lg:grid-cols-3 gap-8">
          {/* Main Info */}
          <div className="lg:col-span-2">
            <div className="bg-white rounded-lg shadow-md p-6 mb-6">
              <h2 className="text-2xl font-bold text-gray-900 mb-4">Event Details</h2>

              <div className="grid grid-cols-2 gap-6 mb-6">
                <div>
                  <span className="text-sm text-gray-600">📅 Date & Time</span>
                  <p className="text-lg font-semibold text-gray-900">{formatDate(gig.gigDate)}</p>
                </div>
                <div>
                  <span className="text-sm text-gray-600">📍 Location</span>
                  <p className="text-lg font-semibold text-gray-900">
                    {gig.venue || gig.location || 'TBA'}
                  </p>
                </div>
              </div>

              <div className="border-t pt-6">
                <h3 className="text-lg font-semibold text-gray-900 mb-2">Description</h3>
                <p className="text-gray-700">
                  {gig.description || 'Join us for an amazing live performance!'}
                </p>
              </div>

              <div className="border-t mt-6 pt-6">
                <h3 className="text-lg font-semibold text-gray-900 mb-4">Artist Info</h3>
                <div className="bg-gray-50 p-4 rounded-lg">
                  <p className="text-gray-900 font-semibold">{gig.artistName || 'Unknown Artist'}</p>
                  <p className="text-sm text-gray-600 mt-1">Artist #{gig.artistId}</p>
                </div>
              </div>
            </div>

            {/* Pledges List */}
            <div className="bg-white rounded-lg shadow-md p-6">
              <h2 className="text-2xl font-bold text-gray-900 mb-4">
                Recent Pledges ({pledges.length})
              </h2>
              {pledges.length === 0 ? (
                <p className="text-gray-600">No pledges yet. Be the first!</p>
              ) : (
                <div className="space-y-3">
                  {pledges.map((pledge) => {
                    const pledgeDate = Array.isArray(pledge.createdAt)
                      ? new Date(pledge.createdAt[0], pledge.createdAt[1] - 1, pledge.createdAt[2])
                      : new Date(pledge.createdAt);

                    return (
                      <div key={pledge.id} className="flex justify-between items-center p-3 bg-gray-50 rounded-lg">
                        <div>
                          <p className="font-semibold text-gray-900">
                            {pledge.fanName || `Fan #${pledge.fanId}`}
                          </p>
                          <p className="text-sm text-gray-600">
                            ${pledge.amount?.toLocaleString()} • {pledgeDate.toLocaleDateString()}
                          </p>
                        </div>
                        <button
                          onClick={() => handleDeletePledge(pledge.id)}
                          className="text-red-600 hover:text-red-800 font-semibold text-sm"
                        >
                          Cancel
                        </button>
                      </div>
                    );
                  })}
                </div>
              )}
            </div>
          </div>

          {/* Sidebar */}
          <div>
            <div className="bg-white rounded-lg shadow-md p-6 sticky top-4">
              <h2 className="text-xl font-bold text-gray-900 mb-4">Funding Status</h2>
              <ProgressBar
                currentAmount={gig.currentAmount || 0}
                fundingGoal={gig.fundingGoal}
                status={gig.status}
              />

              <div className="mt-6 pt-6 border-t space-y-3">
                <div className="flex justify-between">
                  <span className="text-gray-700">Goal:</span>
                  <span className="font-semibold text-gray-900">${gig.fundingGoal.toLocaleString()}</span>
                </div>
                <div className="flex justify-between">
                  <span className="text-gray-700">Pledged:</span>
                  <span className="font-semibold text-blue-600">
                    ${(gig.currentAmount || 0).toLocaleString()}
                  </span>
                </div>
                <div className="flex justify-between">
                  <span className="text-gray-700">Remaining:</span>
                  <span className="font-semibold text-orange-600">
                    ${Math.max(0, gig.fundingGoal - (gig.currentAmount || 0)).toLocaleString()}
                  </span>
                </div>
              </div>

              {gig.status !== 'CONFIRMED' && (
                <button
                  onClick={handleConfirmGig}
                  disabled={confirming}
                  className="w-full mt-6 bg-green-600 text-white font-bold py-2 rounded-lg hover:bg-green-700 transition disabled:bg-gray-400"
                >
                  {confirming ? 'Confirming...' : '✓ Confirm Gig'}
                </button>
              )}

              {gig.status === 'CONFIRMED' && (
                <div className="w-full mt-6 bg-green-100 text-green-800 font-bold py-2 rounded-lg text-center border border-green-400">
                  ✓ CONFIRMED
                </div>
              )}

              <PledgeForm
                gigId={id}
                onPledgeSuccess={fetchGigDetails}
                currentAmount={gig.currentAmount || 0}
                fundingGoal={gig.fundingGoal}
              />
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}
