package com.a3coder.a3store.service;

import com.a3coder.a3store.dto.ContactRequestDto;

public interface IContactService {

    boolean saveContact(ContactRequestDto contactRequestDto);
}
