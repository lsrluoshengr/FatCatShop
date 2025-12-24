package com.cqjtu.FatCatShop.service.impl;

import com.cqjtu.FatCatShop.domain.AdminLog;
import com.cqjtu.FatCatShop.persistence.AdminLogRepository;
import com.cqjtu.FatCatShop.service.AdminLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * AdminLogServiceImpl
 *
 * @author suwen
 */
@Service
public class AdminLogServiceImpl implements AdminLogService {

  @Autowired AdminLogRepository adminLogRepository;

  @Override
  public void save(AdminLog adminLog) {
    adminLogRepository.save(adminLog);
  }

  @Override
  public List<AdminLog> getLog(int id) {
    return adminLogRepository.findAllByAdminId(id);
  }
}
