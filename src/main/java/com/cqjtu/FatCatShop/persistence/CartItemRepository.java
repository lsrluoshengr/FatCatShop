package com.cqjtu.FatCatShop.persistence;

import com.cqjtu.FatCatShop.domain.CartItem;
import org.springframework.data.repository.CrudRepository;

/**
 * CartItemRepository
 *
 * @author suwen
 */
public interface CartItemRepository extends CrudRepository<CartItem, Integer> {}
