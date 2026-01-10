package org.customercrud.app.repository;

import org.customercrud.app.customer.ImportCustomer;
import org.springframework.data.repository.CrudRepository;

public interface ImportCustomerRepository extends CrudRepository<ImportCustomer, Long> {
}