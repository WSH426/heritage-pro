package org.aysf.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.aysf.dao.HeritageDao;
import org.aysf.entity.HeritageEntity;
import org.aysf.service.HeritageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
public class HeritageServiceImpl implements HeritageService {

    @Autowired
    private HeritageDao heritageDao;

    @Override
    public HeritageEntity getHeritageById(Long id) {
        return heritageDao.selectById(id);
    }

    @Override
    public List<HeritageEntity> listHeritages(String heritageType, String province, Integer pageNum, Integer pageSize) {
        int offset = (pageNum - 1) * pageSize;
        return heritageDao.selectByConditions(heritageType, province, offset, pageSize);
    }

    @Override
    public long countHeritages(String heritageType, String province) {
        return heritageDao.countByConditions(heritageType, province);
    }

    @Transactional
    @Override
    public boolean createHeritage(HeritageEntity heritage) {
        if (heritage == null) return false;
        heritage.setStatus(1);
        heritage.setIsDelete(0);
        int result = heritageDao.insert(heritage);
        return result > 0;
    }

    @Transactional
    @Override
    public boolean updateHeritage(HeritageEntity heritage) {
        if (heritage.getHeritageId() == null) return false;
        int result = heritageDao.update(heritage);
        return result > 0;
    }

    @Transactional
    @Override
    public boolean updateStatus(Long id, Integer status) {
        int result = heritageDao.updateStatus(id, status);
        return result > 0;
    }

    @Transactional
    @Override
    public boolean deleteHeritage(Long id) {
        int result = heritageDao.delete(id);
        return result > 0;
    }
}