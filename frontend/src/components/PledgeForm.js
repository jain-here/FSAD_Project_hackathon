import React, { useState } from 'react';
import { pledgeAPI } from '../services/api';

export default function PledgeForm({ gigId, onPledgeSuccess, currentAmount, fundingGoal }) {
  const [amount, setAmount] = useState('');
  const [fanId, setFanId] = useState('');
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');
  const [success, setSuccess] = useState('');
  const [showConfirm, setShowConfirm] = useState(false);

  const handleSubmit = (e) => {
    e.preventDefault();
    if (!amount || !fanId) {
      setError('Please fill in all fields');
      return;
    }
    setShowConfirm(true);
  };

  const handleConfirmPledge = async () => {
    setLoading(true);
    setError('');
    setSuccess('');

    try {
      await pledgeAPI.createPledge({
        gigId: parseInt(gigId),
        fanId: parseInt(fanId),
        amount: parseFloat(amount),
      });

      setSuccess(`✓ Pledge of $${amount} confirmed! Refreshing...`);
      setAmount('');
      setFanId('');
      setShowConfirm(false);

      // Call refresh after 1 second
      setTimeout(() => {
        onPledgeSuccess();
      }, 1000);
    } catch (err) {
      setError(err.response?.data?.message || 'Failed to create pledge. Try again!');
    } finally {
      setLoading(false);
    }
  };

  const canPledge = currentAmount < fundingGoal;

  return (
    <div className="bg-gradient-to-r from-blue-50 to-indigo-50 rounded-lg p-6 border border-blue-200">
      <h3 className="text-lg font-bold text-gray-900 mb-4">Make a Pledge</h3>

      {!canPledge && (
        <div className="bg-green-100 border border-green-400 text-green-800 px-4 py-3 rounded mb-4">
          ✓ This gig is fully funded! Pledges are closed.
        </div>
      )}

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

      {!showConfirm ? (
        <form onSubmit={handleSubmit} disabled={!canPledge}>
          <div className="mb-4">
            <label className="block text-gray-700 font-semibold mb-2">Fan ID</label>
            <input
              type="number"
              value={fanId}
              onChange={(e) => setFanId(e.target.value)}
              placeholder="Enter your fan ID (try 1-5)"
              disabled={!canPledge || loading}
              className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:outline-none focus:border-blue-500 disabled:bg-gray-100"
            />
          </div>

          <div className="mb-4">
            <label className="block text-gray-700 font-semibold mb-2">Pledge Amount ($)</label>
            <input
              type="number"
              step="1000"
              min="1000"
              value={amount}
              onChange={(e) => setAmount(e.target.value)}
              placeholder="Enter pledge amount (min $1000)"
              disabled={!canPledge || loading}
              className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:outline-none focus:border-blue-500 disabled:bg-gray-100"
            />
          </div>

          <button
            type="submit"
            disabled={!canPledge || loading || !amount || !fanId}
            className="w-full bg-blue-600 text-white font-bold py-3 rounded-lg hover:bg-blue-700 transition disabled:bg-gray-400 disabled:cursor-not-allowed text-lg"
          >
            {loading ? 'Processing...' : 'Review Pledge'}
          </button>
        </form>
      ) : (
        <div className="border-2 border-blue-300 bg-white rounded-lg p-6">
          <h4 className="text-xl font-bold text-gray-900 mb-4">Confirm Your Pledge</h4>
          <div className="space-y-3 mb-6">
            <div className="flex justify-between items-center pb-3 border-b">
              <span className="text-gray-700">Fan ID:</span>
              <span className="font-bold text-lg text-blue-600">#{fanId}</span>
            </div>
            <div className="flex justify-between items-center pb-3 border-b">
              <span className="text-gray-700">Pledge Amount:</span>
              <span className="font-bold text-lg text-green-600">${parseFloat(amount).toLocaleString()}</span>
            </div>
            <div className="flex justify-between items-center">
              <span className="text-gray-700">Remaining Goal:</span>
              <span className="font-bold text-orange-600">${(fundingGoal - currentAmount - parseFloat(amount || 0)).toLocaleString()}</span>
            </div>
          </div>

          <div className="flex gap-3">
            <button
              onClick={() => setShowConfirm(false)}
              disabled={loading}
              className="flex-1 bg-gray-400 text-white font-bold py-3 rounded-lg hover:bg-gray-500 transition"
            >
              Back
            </button>
            <button
              onClick={handleConfirmPledge}
              disabled={loading}
              className="flex-1 bg-green-600 text-white font-bold py-3 rounded-lg hover:bg-green-700 transition disabled:bg-gray-400 disabled:cursor-not-allowed flex items-center justify-center gap-2"
            >
              {loading ? 'Confirming...' : '✓ Confirm Pledge'}
            </button>
          </div>
        </div>
      )}
    </div>
  );
}
