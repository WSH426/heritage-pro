import request from '@/utils/request'

export function getArtists(params) {
  return request({
    url: '/api/artists',
    method: 'get',
    params
  })
}

export function getArtistByHeritage(heritageId) {
  return request({
    url: '/api/artists',
    method: 'get',
    params: { heritageId }
  })
}

export function createArtist(data) {
  return request({
    url: '/api/artists',
    method: 'post',
    data
  })
}

export function updateArtist(id, data) {
  return request({
    url: `/api/artists/${id}`,
    method: 'put',
    data
  })
}

export function deleteArtist(id) {
  return request({
    url: `/api/artists/${id}`,
    method: 'delete'
  })
}
