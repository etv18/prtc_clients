package com.practice.prtc_store;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.annotation.Rollback;

import com.practice.prtc_store.models.Client;
import com.practice.prtc_store.services.ClientsRepository;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Rollback(value = false)
public class ClientRepositoryTest {

    @Autowired
    private ClientsRepository repo;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    public void testCreateClient() {
        Client client = new Client();
        client.setName("Emmanuel Tavarez");
        client.setEmail("5@gmail.com");
        client.setAddress("Guanabano, Moca");
        client.setTelephone("8490005555");

        Client savedClient = repo.save(client);
        Client existClient = entityManager.find(Client.class, savedClient.getId());

        assertEquals(savedClient.getEmail(), existClient.getEmail());
    }
}
