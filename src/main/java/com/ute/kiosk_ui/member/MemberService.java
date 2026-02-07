package com.ute.kiosk_ui.member;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MemberService {

    private final MemberRepository repo;

    public MemberService(MemberRepository repo) {
        this.repo = repo;
    }

    public List<Member> getAll() {
        return repo.findAll();
    }

    public Member create(Member m) {
        m.setId(null); // đảm bảo tạo mới
        // ✅ nếu client gửi avatarUrl thì repo.save sẽ lưu bình thường
        return repo.save(m);
    }

    public Optional<Member> update(String id, Member m) {
        return repo.findById(id).map(existing -> {
            existing.setFullName(m.getFullName());
            existing.setRole(m.getRole());
            existing.setDepartment(m.getDepartment());
            existing.setEmail(m.getEmail());
            existing.setPhone(m.getPhone());
            existing.setMajor(m.getMajor());
            existing.setExpertise(m.getExpertise());
            existing.setBirthDate(m.getBirthDate());

            // ✅ BẠN ĐANG THIẾU DÒNG NÀY
            existing.setAvatarUrl(m.getAvatarUrl());

            return repo.save(existing);
        });
    }

    public boolean delete(String id) {
        if (!repo.existsById(id)) return false;
        repo.deleteById(id);
        return true;
    }
}
