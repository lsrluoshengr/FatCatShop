package com.cqjtu.FatCatShop.persistence;

import com.cqjtu.FatCatShop.domain.Cart;
import com.cqjtu.FatCatShop.domain.Customer;
import org.springframework.data.repository.CrudRepository;

/**
 * CartRepository
 *
 * @author suwen
 */
public interface CartRepository extends CrudRepository<Cart, Integer> {
  /**
   * 购物车信息
   *
   * @param customer 顾客信息
   */
  Cart findByCustomer(Customer customer);
}
