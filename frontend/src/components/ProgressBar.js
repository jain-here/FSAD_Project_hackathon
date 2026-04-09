import React from 'react';

export default function ProgressBar({ currentAmount, fundingGoal, status }) {
  const percentage = Math.min((currentAmount / fundingGoal) * 100, 100);
  const isConfirmed = status === 'CONFIRMED';

  return (
    <div className="w-full">
      <div className="flex justify-between mb-2">
        <span className="text-sm font-semibold text-gray-700">
          ${currentAmount.toLocaleString()} / ${fundingGoal.toLocaleString()}
        </span>
        <span className={`text-sm font-bold px-3 py-1 rounded-full ${
          isConfirmed
            ? 'bg-green-100 text-green-800'
            : 'bg-yellow-100 text-yellow-800'
        }`}>
          {isConfirmed ? '✓ CONFIRMED!' : 'PENDING'}
        </span>
      </div>
      <div className="w-full bg-gray-200 rounded-full h-4 overflow-hidden">
        <div
          className={`h-full transition-all duration-500 ${
            isConfirmed
              ? 'bg-gradient-to-r from-green-400 to-green-600'
              : 'bg-gradient-to-r from-blue-400 to-blue-600'
          }`}
          style={{ width: `${percentage}%` }}
        />
      </div>
      <span className="text-xs text-gray-500 mt-1 block">
        {percentage.toFixed(1)}% funded
      </span>
    </div>
  );
}
