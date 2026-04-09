import React from 'react';
import RegionHeatmap from '../components/RegionHeatmap';

export default function Analytics() {
  return (
    <div className="min-h-screen bg-gray-50">
      {/* Header */}
      <div className="bg-gradient-to-r from-green-600 to-teal-600 text-white py-8">
        <div className="max-w-6xl mx-auto px-4">
          <h1 className="text-4xl font-bold mb-2">📊 Analytics Dashboard</h1>
          <p className="text-lg text-green-100">
            Geographic insights into pledge distribution
          </p>
        </div>
      </div>

      {/* Content */}
      <div className="max-w-6xl mx-auto px-4 py-8">
        <div className="grid grid-cols-1 md:grid-cols-3 gap-6 mb-8">
          {/* Stats Cards */}
          <div className="bg-white rounded-lg shadow-md p-6">
            <h3 className="text-gray-600 text-sm font-semibold mb-2">Total Pledges</h3>
            <p className="text-3xl font-bold text-gray-900">1,245</p>
            <p className="text-xs text-gray-500 mt-2">↑ 12% from last week</p>
          </div>

          <div className="bg-white rounded-lg shadow-md p-6">
            <h3 className="text-gray-600 text-sm font-semibold mb-2">Total Amount</h3>
            <p className="text-3xl font-bold text-gray-900">$245K</p>
            <p className="text-xs text-gray-500 mt-2">↑ 8% from last week</p>
          </div>

          <div className="bg-white rounded-lg shadow-md p-6">
            <h3 className="text-gray-600 text-sm font-semibold mb-2">Cities Covered</h3>
            <p className="text-3xl font-bold text-gray-900">42</p>
            <p className="text-xs text-gray-500 mt-2">Across 8 states</p>
          </div>
        </div>

        {/* Heatmap */}
        <RegionHeatmap />
      </div>
    </div>
  );
}
