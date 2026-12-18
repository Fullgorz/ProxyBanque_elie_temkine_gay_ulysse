package org.formation.proxybanque.repository;

import org.formation.proxybanque.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Long> {

}
