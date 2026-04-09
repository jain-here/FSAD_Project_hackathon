import axios from 'axios';

const API_BASE = 'http://localhost:8080/api';

const api = axios.create({
  baseURL: API_BASE,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Gig APIs
export const gigAPI = {
  getAllGigs: () => api.get('/gigs'),
  getGigById: (id) => api.get(`/gigs/${id}`),
  createGig: (data) => api.post('/gigs', data),
  updateGig: (id, data) => api.put(`/gigs/${id}`, data),
  deleteGig: (id) => api.delete(`/gigs/${id}`),
  confirmGig: (id) => api.put(`/gigs/${id}/confirm`),
  getGigsByStatus: (status) => api.get(`/gigs/status/${status}`),
  getTrendingGigs: () => api.get('/gigs/trending'),
};

// Pledge APIs
export const pledgeAPI = {
  createPledge: (data) => api.post('/pledges', data),
  getPledgesByGig: (gigId) => api.get(`/pledges/gig/${gigId}`),
  getPledgesByFan: (fanId) => api.get(`/pledges/fan/${fanId}`),
  deletePledge: (id) => api.delete(`/pledges/${id}`),
  getPledgeDensity: () => api.get('/pledges/density/overall'),
};

// Artist APIs
export const artistAPI = {
  getAllArtists: () => api.get('/artists'),
  getArtistById: (id) => api.get(`/artists/${id}`),
  createArtist: (data) => api.post('/artists', data),
  getArtistGigs: (artistId) => api.get(`/artists/${artistId}/gigs`),
};

// Fan APIs
export const fanAPI = {
  getAllFans: () => api.get('/fans'),
  getFanById: (id) => api.get(`/fans/${id}`),
  createFan: (data) => api.post('/fans', data),
  getFanPledges: (fanId) => api.get(`/fans/${fanId}/pledges`),
};

export default api;
