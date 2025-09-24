package com.practice.prtc_store.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import com.practice.prtc_store.services.ClientsRepository;

import jakarta.validation.Valid;

import com.practice.prtc_store.models.Client;
import com.practice.prtc_store.models.ClientDto;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
@RequestMapping("/clients")
public class ClientController {

    @Autowired
    private ClientsRepository repo;

    @GetMapping({ "", "/" })
    public String showClientList(Model model) {
        List<Client> clients = repo.findAll();
        model.addAttribute("clients", clients);
        return "clients/index";
    }

    @GetMapping("/create")
    public String showCreateView(Model model) {
        ClientDto clientDto = new ClientDto();
        model.addAttribute("clientDto", clientDto);

        return "clients/create";
    }

    @PostMapping("/create")
    public String createClient(@Valid @ModelAttribute ClientDto clientDto, BindingResult result) {

        if (result.hasErrors())
            return "clients/create";

        Client client = new Client();
        client.setName(clientDto.getName());
        client.setEmail(clientDto.getEmail());
        client.setTelephone(clientDto.getTelephone());
        client.setAddress(clientDto.getAddress());

        repo.save(client);
        return "redirect:/clients";
    }

    @GetMapping("/delete")
    public String getMethodName(@RequestParam int id) {
        try {
            Client client = repo.findById(id).get();
            repo.delete(client);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/clients";
    }

    @GetMapping("/edit")
    public String showEditView(Model model, @RequestParam int id) {
        try {
            Client client = repo.findById(id).get();
            model.addAttribute("client", client);

            ClientDto clientDto = new ClientDto();
            clientDto.setName(client.getName());
            clientDto.setEmail(client.getEmail());
            clientDto.setAddress(client.getAddress());
            clientDto.setTelephone(client.getTelephone());

            model.addAttribute("clientDto", clientDto);
        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/clients";
        }
        return "clients/edit";
    }

    @PostMapping("/edit")
    public String updateClient(
            Model model,
            @RequestParam int id,
            @Valid @ModelAttribute ClientDto clientDto,
            BindingResult result) {

        Client client = repo.findById(id).get();
        // model.addAttribute("client", client);

        if (result.hasErrors())
            return "/clients/edit";

        client.setName(clientDto.getName());
        client.setEmail(clientDto.getEmail());
        client.setAddress(clientDto.getAddress());
        client.setTelephone(clientDto.getTelephone());

        repo.save(client);

        return "redirect:/clients";
    }

}
