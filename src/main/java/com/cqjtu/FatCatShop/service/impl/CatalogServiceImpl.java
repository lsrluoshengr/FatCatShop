package com.cqjtu.FatCatShop.service.impl;

import com.cqjtu.FatCatShop.domain.Catalog;
import com.cqjtu.FatCatShop.persistence.CatalogRepository;
import com.cqjtu.FatCatShop.service.CatalogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * CatalogServiceImpl
 *
 * @author suwen
 */
@Service
public class CatalogServiceImpl implements CatalogService {

  @Autowired CatalogRepository catalogRepository;

  @Override
  public Iterable<Catalog> getAllCatalogs() {
    return catalogRepository.findAll();
  }
}
