package com.cqjtu.FatCatShop.service.impl;

import com.cqjtu.FatCatShop.domain.Catalog;
import com.cqjtu.FatCatShop.domain.Category;
import com.cqjtu.FatCatShop.persistence.CategoryRepository;
import com.cqjtu.FatCatShop.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * CategoryServiceImpl
 *
 * @author suwen
 */
@Service
public class CategoryServiceImpl implements CategoryService {

  @Autowired CategoryRepository categoryRepository;

  @Override
  public List<Category> getAllByCatalog(Catalog catalog) {
    return categoryRepository.getAllByCatalog(catalog);
  }

  @Override
  public void addCategory(Category ca) {
    categoryRepository.save(ca);
  }

  @Override
  public void deleteCategory(int id) {
    categoryRepository.deleteById(id);
  }
}
