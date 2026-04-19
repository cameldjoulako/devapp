package com.cameldjoulako.devapp.repository;

import com.cameldjoulako.devapp.entity.Contact;
import org.springframework.data.repository.CrudRepository;

public interface ContactRepository extends CrudRepository<Contact, Long> {
}
