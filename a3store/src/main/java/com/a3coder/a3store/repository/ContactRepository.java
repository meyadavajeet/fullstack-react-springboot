package com.a3coder.a3store.repository;

import com.a3coder.a3store.entity.Contact;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactRepository extends JpaRepository<Contact, Long> {
}
