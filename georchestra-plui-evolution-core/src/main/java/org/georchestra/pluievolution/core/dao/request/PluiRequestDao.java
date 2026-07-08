package org.georchestra.pluievolution.core.dao.request;

import java.util.List;
import java.util.UUID;

import org.georchestra.pluievolution.core.dao.QueryDslDao;
import org.georchestra.pluievolution.core.entity.request.PluiRequestEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

//@SuppressWarnings("squid:S100")
@Repository
public interface PluiRequestDao extends QueryDslDao<PluiRequestEntity, Long> {

    Page<PluiRequestEntity> findAll(Pageable pageable);

    /**
     * Permet de trouver un PluiRequestEntity à partir de son uuid
     * @param uuid
     * @return
     */
    PluiRequestEntity findByUuid(UUID uuid);

    /**
     * Permet de supprimer une piece jointe a partir de son uuid
     * @param uuid
     */
    void deleteByUuid(UUID uuid);

    /**
     * Permet de trouver toutes les PluiRequestEntity correspondant à un id Redmine
     * (peut retourner plusieurs résultats en cas de doublons)
     * @param redmineId
     * @return
     */
    List<PluiRequestEntity> findAllByRedmineId(Integer redmineId);

}
