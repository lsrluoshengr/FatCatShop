package com.cqjtu.FatCatShop.persistence;

import com.cqjtu.FatCatShop.domain.Catalog;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

/**
 * CatalogRepository
 *
 * @author suwen
 */
public interface CatalogRepository extends CrudRepository<Catalog, Integer> {
  List<Catalog> findAllByStatus(int status);
}
