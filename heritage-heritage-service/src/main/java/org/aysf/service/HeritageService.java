package org.aysf.service;

import org.aysf.entity.HeritageEntity;

import java.util.List;

public interface HeritageService {

    HeritageEntity getHeritageById(Long id);

    List<HeritageEntity> listHeritages(String heritageType, String province, Integer pageNum, Integer pageSize);

    long countHeritages(String heritageType, String province);

    boolean createHeritage(HeritageEntity heritage);

    boolean updateHeritage(HeritageEntity heritage);

    boolean updateStatus(Long id, Integer status);

    boolean deleteHeritage(Long id);
}