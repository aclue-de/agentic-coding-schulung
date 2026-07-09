package de.rewe.marketbasket.data.repository;

import de.rewe.marketbasket.data.entity.BaseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

/** Common repository base (data layer, works with entities). */
@NoRepositoryBean
public interface BaseRepository<E extends BaseEntity, ID> extends JpaRepository<E, ID> {
}
