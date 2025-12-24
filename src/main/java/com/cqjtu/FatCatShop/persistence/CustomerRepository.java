package com.cqjtu.FatCatShop.persistence;

import com.cqjtu.FatCatShop.domain.Customer;
import org.springframework.data.repository.CrudRepository;

/**
 * CustomerRepository
 *
 * @author suwen
 */
public interface CustomerRepository extends CrudRepository<Customer, Integer> {
  Customer findByUsername(String username);
}
