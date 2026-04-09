import React from 'react';
import { Link } from 'react-router-dom';
import ProgressBar from './ProgressBar';

export default function GigCard({ gig }) {
  const formatDate = (dateString) => {
    return new Date(dateString).toLocaleDateString('en-US', {
      month: 'short',
      day: 'numeric',
      year: 'numeric',
    });
  };

  return (
    <Link to={`/gig/${gig.id}`}>
      <div className="bg-white rounded-lg shadow-md hover:shadow-lg transition-shadow p-6 cursor-pointer">
        <div className="flex justify-between items-start mb-3">
          <div>
            <h3 className="text-lg font-bold text-gray-900">{gig.title}</h3>
            <p className="text-sm text-gray-600">by {gig.artist?.name || 'Unknown Artist'}</p>
          </div>
        </div>

        <div className="grid grid-cols-2 gap-3 mb-4 text-sm">
          <div>
            <span className="text-gray-600">📍 Venue:</span>
            <p className="font-semibold text-gray-900">{gig.venue || gig.location}</p>
          </div>
          <div>
            <span className="text-gray-600">📅 Date:</span>
            <p className="font-semibold text-gray-900">{formatDate(gig.gigDate)}</p>
          </div>
        </div>

        <div className="mb-4">
          <ProgressBar
            currentAmount={gig.currentAmount || 0}
            fundingGoal={gig.fundingGoal}
            status={gig.status}
          />
        </div>

        <div className="flex justify-between items-center text-xs text-gray-500">
          <span>📊 {gig.pledges?.length || 0} pledges</span>
          <span className="text-blue-600 font-semibold">View Details →</span>
        </div>
      </div>
    </Link>
  );
}
