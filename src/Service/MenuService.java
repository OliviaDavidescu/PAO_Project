package Service;

import Menu.Menu;
import Repositories.MenuRepository;
import java.util.List;
import java.util.Scanner;
import Products.*;

public class MenuService {
    private MenuRepository menuRepository;

    public MenuService(MenuRepository menuRepository) {
        this.menuRepository = menuRepository;
    }


    public void displayMenus(List<Menu> menus) {
        for (Menu menu : menus) {
            System.out.println("Menu: " + menu.getName());
            for (Product product : menu.getProducts()) {
                product.display();
                System.out.println();
            }
        }
    }
}
