package com.baummann.rentalsystem.data;

import com.baummann.rentalsystem.model.Member;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// A class that contains the registry of members in a hashmap
public class MemberRegistry {

    // Initializes a hashmap to store members each with unique id (key id value member)
    private Map<Integer, Member> members = new HashMap<>();

    public void addMember(Member member) { members.put(member.getId(), member); }

    public Member findMemberById(int id) { return members.get(id); }

    // Prints all members to console
    public void listMembers() { members.values().forEach(System.out::println); }

    // Makes a copy of the original data to sort through members outside the class
    public List<Member> getAllMembers() { return new ArrayList<>(members.values());}
}
