package org.aysf.service;


import org.aysf.entity.ArtistEntity;

import java.util.List;

public interface ArtistService {

    ArtistEntity getArtistById(Long id);

    List<ArtistEntity> listArtists(Long heritageId, String userId, Integer pageNum, Integer pageSize);

    long countArtists(Long heritageId, String userId);

    boolean updateArtist(ArtistEntity artist);

    boolean updateStatus(Long id, Integer status);

    boolean deleteArtist(Long id);

    boolean createArtist(ArtistEntity artist);

    boolean toggleStatus(Long id);
}
