package com.cqjtu.FatCatShop.service.impl;

import com.cqjtu.FatCatShop.domain.Cart;
import com.cqjtu.FatCatShop.domain.CartItem;
import com.cqjtu.FatCatShop.domain.Customer;
import com.cqjtu.FatCatShop.persistence.CartItemRepository;
import com.cqjtu.FatCatShop.persistence.CartRepository;
import com.cqjtu.FatCatShop.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * CartServiceImpl
 *
 * @author suwen
 */
@Service
public class CartServiceImpl implements CartService {
  @Autowired private CartRepository cartRepository;
  @Autowired private CartItemRepository cartItemRepository;

  @Override
  public Cart getCart(Customer customer) {
    return cartRepository.findByCustomer(customer);
  }

  @Override
  public Cart saveCart(Cart cart) {
    return cartRepository.save(cart);
  }

  @Override
  public void removeCartItem(int cartItemId) {
    cartItemRepository.deleteById(cartItemId);
  }

  @Override
  public void selectedCartItem(int cartItemId, int selected) {
    CartItem item = cartItemRepository.findById(cartItemId).orElseThrow(RuntimeException::new);
    item.setSelected(selected);
    cartItemRepository.save(item);
  }
}
