package com.cqjtu.FatCatShop.persistence;

import com.cqjtu.FatCatShop.domain.AdminLog;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

/**
 * AdminLogRepository
 *
 * @author suwen
 */
public interface AdminLogRepository extends CrudRepository<AdminLog, Integer> {

  List<AdminLog> findAllByAdminId(int id);
}
