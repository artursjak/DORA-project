package be.howest.adria.infrastructure.persistence.migrations;

import be.howest.adria.application.contracts.repositories.BountyRepo;
import be.howest.adria.application.contracts.repositories.ItemRepo;
import be.howest.adria.application.contracts.repositories.UserRepo;
import be.howest.adria.domain.dora.Bounty;
import be.howest.adria.domain.dora.Deadline;
import be.howest.adria.domain.dora.Item;
import be.howest.adria.domain.dora.User;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


public class Seeder {
    private final UserRepo userRepository;
    private final BountyRepo bountyRepository;
    private final ItemRepo itemRepository;

    public Seeder(
            UserRepo userRepository,
            BountyRepo bountyRepository,
            ItemRepo itemRepository
    ) {
        this.userRepository = userRepository;
        this.bountyRepository = bountyRepository;
        this.itemRepository = itemRepository;
    }

    public void seed() {
        User normalUser = User.create(UUID.fromString("550e8400-e29b-41d4-a716-446655440000"), "Normal User", false);
        User admin = User.create(UUID.fromString("6fa459ea-ee8a-3ca4-894e-db77e160355e"), "admin", true);
        User user1 = User.create("John Doe");
        User user2 = User.create("Jane Woke");
        User user3 = User.create("Jack Black");
        userRepository.save(user1);
        userRepository.save(user2);
        userRepository.save(user3);
        userRepository.save(normalUser);
        userRepository.save(admin);
        List<Item> items = new ArrayList<>();
        items.add(Item.create("Pickaxe", "A tool to retrieve stones", 50, false));
        items.add(Item.create("Axe", "A tool to retrieve wood", 50, false));
        items.add(Item.create("Coal", "A stone to fuel machines", 20, true));
        items.add(Item.create("Gold", "An ore make jewelery", 20000, true));
        items.add(Item.create("Iron", "An ore to create items ", 200, true));
        items.add(Item.create("Helmet", "A piece of equipement to protect your head", 20, false));
        items.add(Item.create("Grapling hook", "A tool to scale things", 20, false));
        items.add(Item.create("Shovel", "A piece of equipment to dig a hole", 100, false));
        items.add(Item.create("Drill", "A piece of equipment to break stones", 300, false));
        items.add(Item.create("Water", "A refreshing drink to keep you hydrated", 5, false));
        items.add(Item.create("Jenever", "A Liquid that can lift your spirits and warm you up", 2.5, false));
        items.add(Item.create("Jägermeister", "A Liquid that can lift your spirits and warm you up", 4, false));
        items.add(Item.create("Topaz", "A purple stone to put in jewelery", 20, true));
        items.add(Item.create("Lapis Lazuli", "A blue stone to put in jewelery", 20, true));
        items.add(Item.create("Emerald", "A green stone to put in jewelery", 20, true));
        for (Item item : items) {
            itemRepository.save(item);
        }
        Deadline deadline = Deadline.create("01-10-2004");
        List<Bounty> bounties = new ArrayList<>();
        bounties.add(Bounty.create("Coal", 500, 1.5, user1, deadline));
        bounties.add(Bounty.create("Diamond", 5000, 0.5, user2, deadline));
        bounties.add(Bounty.create("Iron", 100, 1, user3, deadline));
        bounties.add(Bounty.create("Topaz", 7000, 1, user2, deadline));
        bounties.add(Bounty.create("Lapis lazuli", 800, 1, user3, deadline));
        bounties.add(Bounty.create("Gold", 11000, 1, user1, deadline));
        bounties.add(Bounty.create("Bronze", 1000, 1, user3, deadline));
        bounties.add(Bounty.create("Redstone", 1600, 1, user1, deadline));
        bounties.add(Bounty.create("Dark Oak Wood", 20, 1, user3, deadline));
        bounties.add( Bounty.create("Birch Oak Wood", 30, 1, user2, deadline));
        bounties.add( Bounty.create("Oak Wood", 70, 1, user3, deadline));
        bounties.add( Bounty.create("Acacia Wood", 800, 1, user2, deadline));
        bounties.add( Bounty.create("Stone", 90, 1, user1, deadline));
        bounties.add( Bounty.create("Emerald", 17000, 1, user3, deadline));
        bounties.add( Bounty.create("Copper", 120, 1, user1, deadline));
        for (Bounty bounty : bounties) {
            bountyRepository.save(bounty);
        }
        // Seed the repositories
    }
}
