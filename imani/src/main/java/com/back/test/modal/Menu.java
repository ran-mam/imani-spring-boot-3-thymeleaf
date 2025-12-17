package com.back.test.modal;

import java.util.List;
import java.util.stream.Collectors;

import com.back.test.dto.MenuDto;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Menu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private PostType postType;

    @ManyToOne(fetch = FetchType.LAZY)
    private Menu parentMenu;

    @OneToMany(mappedBy = "parentMenu", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Menu> childMenus;

    @JsonIgnore
    public MenuDto getDto() {
        MenuDto dto = new MenuDto();
        dto.setId(id);
        dto.setParentMenuId(this.getParentMenu() != null ? this.getParentMenu().getId() : null);
        dto.setName(postType.getName());
        dto.setChildMenus(childMenus.stream().map(Menu::getDto).collect(Collectors.toList()));

        return dto;
    }

    public void addChildMenu(Menu child) {
        childMenus.add(child);
        child.setParentMenu(this);
    }

    public void removeChildMenu(Menu child) {
        childMenus.remove(child);
        child.setParentMenu(null);
    }
}

// [
//     {
//         "id": 2,
//         "name": "Annonces importantes",
//         "childMenus": [
//             {
//                 "id": 25,
//                 "name": "Meditation du jour",
//                 "parentMenuId": 2
//             }
//         ]
//     },
//     {
//         "id": 3,
//         "name": "Culte en Ligne"
//     },
//     {
//         "id": 25,
//         "name": "Meditation du jour",
//         "parentMenuId": 2
//     }
// ]