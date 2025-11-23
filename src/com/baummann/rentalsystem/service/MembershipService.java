package com.baummann.rentalsystem.service;

import com.baummann.rentalsystem.data.MemberRegistry;
import com.baummann.rentalsystem.model.Member;
import com.baummann.rentalsystem.service.pricing.PricePolicy;

// A class that contains business-logic to handle the registry of members
public class MembershipService {
    private final MemberRegistry registry;

    public MembershipService(MemberRegistry registry) {
        this.registry = registry;
    }

    public void addMember(int id, String name, PricePolicy policy) {
        if (registry.findMemberById(id) != null) { // If the registry can find a member with the same id it will print a message to console and go back
            System.out.println("Medlem med medlemsnummer " + id + " finns redan.");
            return;
        }
        Member member = new Member(id, name, policy); // Otherwise it will create a new member-object and add it to registry
        registry.addMember(member);
        System.out.println("Ny medlem tillagd: " + member);
    }

    public Member findMemberById(int id) {
        return registry.findMemberById(id);
    }

    public void listMembers() {
        registry.listMembers();
    }

    // Method to change membership level
    public void changeMemberPolicy(int id, PricePolicy policy) {
        Member member = registry.findMemberById(id);
        if (member != null) {
            member.setPolicy(policy);
            System.out.println("Medlemskap uppdaterat: " + member);
        } else {
            System.out.println("Medlem med medlemsnummer " + id + " hittades inte");
        }
    }

    // Method to calculate total reveneue from membership-fees and returns it as a double
    public double calculateMembershipRevenue() {
        double total = 0.0;
        for (Member member : registry.getAllMembers()) {
            total += member.getPolicy().getMembershipFee();
        }
        return total;
    }
}
