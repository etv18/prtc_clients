package com.practice.prtc_store.services;

import org.springframework.data.jpa.repository.JpaRepository;

import com.practice.prtc_store.models.Client;

public interface ClientsRepository extends JpaRepository<Client, Integer> {

}
