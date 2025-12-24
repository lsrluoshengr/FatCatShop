package com.cqjtu.FatCatShop.persistence;

import com.cqjtu.FatCatShop.domain.Attention;
import com.cqjtu.FatCatShop.domain.Customer;
import com.cqjtu.FatCatShop.domain.Goods;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

/**
 * AttentionRepository
 *
 * @author suwen
 */
public interface AttentionRepository extends CrudRepository<Attention, Integer> {
  Attention findByCustomerAndGoods(Customer customer, Goods goods);

  List<Attention> findAllByCustomer(Customer customer);

  List<Attention> findAllByGoods(Goods goods);

  long countAllByGoods(Goods goods);

  Page<Attention> findAllByCustomer(Customer customer, Pageable pageable);
}
