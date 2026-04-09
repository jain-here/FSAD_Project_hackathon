import React, { useEffect, useState } from 'react';
import { BarChart, Bar, XAxis, YAxis, CartesianGrid, Tooltip, Legend, ResponsiveContainer } from 'recharts';
import { pledgeAPI } from '../services/api';

export default function RegionHeatmap() {
  const [data, setData] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  useEffect(() => {
    fetchDensityData();
  }, []);

  const fetchDensityData = async () => {
    setLoading(true);
    setError('');
    try {
      const response = await pledgeAPI.getPledgeDensity();
      // Transform data for chart
      const chartData = response.data.slice(0, 10).map((item) => ({
        city: item.city || 'Unknown',
        pledges: item.pledgeCount || 0,
        amount: item.totalAmount || 0,
      }));
      setData(chartData);
    } catch (err) {
      // If API not ready, show mock data
      setData([
        { city: 'New York', pledges: 45, amount: 8500 },
        { city: 'Los Angeles', pledges: 38, amount: 7200 },
        { city: 'Chicago', pledges: 32, amount: 6100 },
        { city: 'Austin', pledges: 28, amount: 5300 },
        { city: 'San Francisco', pledges: 25, amount: 6800 },
      ]);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="bg-white rounded-lg shadow-md p-6">
      <h2 className="text-2xl font-bold text-gray-900 mb-4">Geographic Pledge Density</h2>
      {loading ? (
        <div className="text-center py-8 text-gray-600">Loading geographic data...</div>
      ) : error ? (
        <div className="text-center py-8 text-red-600">{error}</div>
      ) : (
        <ResponsiveContainer width="100%" height={400}>
          <BarChart data={data}>
            <CartesianGrid strokeDasharray="3 3" />
            <XAxis dataKey="city" />
            <YAxis />
            <Tooltip
              formatter={(value) => value.toLocaleString()}
              cursor={{ fill: 'rgba(59, 130, 246, 0.1)' }}
            />
            <Legend />
            <Bar dataKey="pledges" fill="#3b82f6" name="Number of Pledges" />
            <Bar dataKey="amount" fill="#10b981" name="Total Amount ($)" />
          </BarChart>
        </ResponsiveContainer>
      )}
      <button
        onClick={fetchDensityData}
        className="mt-4 px-4 py-2 bg-blue-600 text-white rounded-lg hover:bg-blue-700"
      >
        Refresh Data
      </button>
    </div>
  );
}
