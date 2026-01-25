package org.aysf.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.aysf.dao.ArtistDao;
import org.aysf.entity.ArtistEntity;
import org.aysf.service.ArtistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
public class ArtistServiceImpl implements ArtistService {

    @Autowired
    private ArtistDao artistDao;

    @Override
    public ArtistEntity getArtistById(Long id) {
        return artistDao.selectById(id);
    }

    @Override
    public List<ArtistEntity> listArtists(Long heritageId, String userId, Integer pageNum, Integer pageSize) {
        int offset = (pageNum - 1) * pageSize;
        return artistDao.selectByConditions(heritageId, userId, offset, pageSize);
    }

    @Override
    public long countArtists(Long heritageId, String userId) {
        return artistDao.countByConditions(heritageId, userId);
    }

    @Transactional
    @Override
    public boolean createArtist(ArtistEntity artist) {
        if (artist == null) return false;
        artist.setStatus(1);
        artist.setIsDelete(0);
        int result = artistDao.insert(artist);
        return result > 0;
    }

    @Transactional
    @Override
    public boolean updateArtist(ArtistEntity artist) {
        if (artist.getArtistId() == null) return false;
        int result = artistDao.update(artist);
        return result > 0;
    }

    @Transactional
    @Override
    public boolean updateStatus(Long id, Integer status) {
        int result = artistDao.updateStatus(id, status);
        return result > 0;
    }

    @Transactional
    @Override
    public boolean toggleStatus(Long id) {
        // 先查出当前状态
        ArtistEntity artist = artistDao.selectById(id);
        if (artist == null || artist.getIsDelete() == 1) {
            return false; // 不存在或已删除
        }

        // 翻转状态：0 → 1，1 → 0
        Integer newStatus = (artist.getStatus() == 1) ? 0 : 1;

        // 更新状态
        int result = artistDao.updateStatus(id, newStatus);
        return result > 0;
    }

    @Transactional
    @Override
    public boolean deleteArtist(Long id) {
        int result = artistDao.delete(id);
        return result > 0;
    }
}