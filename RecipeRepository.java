package com.example.quickyummy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RecipeRepository {

    public static List<Recipe> getAllRecipes() {
        List<Recipe> recipes = new ArrayList<>();

        // 1. Snacks sucrés
        recipes.add(new Recipe(
                "s1",
                "Mini Pancakes Moelleux",
                "Snacks sucrés",
                "10 min",
                "5 min",
                4,
                "Facile",
                "Des mini pancakes ultra moelleux et dorés, parfaits pour le goûter ou le petit-déjeuner.",
                Arrays.asList("150g de farine", "1 sachet de sucre vanillé", "1 sachet de levure chimique", "1 œuf", "125ml de lait", "20g de sucre"),
                Arrays.asList(
                        "Dans un saladier, mélangez la farine, le sucre et la levure.",
                        "Ajoutez l'œuf et le lait progressivement en remuant pour éviter les grumeaux.",
                        "Faites chauffer une poêle légèrement huilée à feu moyen.",
                        "Versez de petites portions de pâte pour former des mini pancakes.",
                        "Retournez dès l'apparition de bulles et laissez cuire 1 minute de l'autre côté."
                ),
                android.R.drawable.ic_menu_gallery,
                true,
                true
        ));

        recipes.add(new Recipe(
                "s2",
                "Crêpes Légères & Rapides",
                "Snacks sucrés",
                "10 min",
                "15 min",
                6,
                "Facile",
                "La recette classique de crêpes rapides, fines et savoureuses.",
                Arrays.asList("250g de farine", "50cl de lait", "3 œufs", "50g de beurre fondu", "1 pincée de sel", "1 c. à soupe de sucre"),
                Arrays.asList(
                        "Mettez la farine dans un grand saladier et formez un puits.",
                        "Ajoutez les œufs, le sucre et le sel, puis versez le lait peu à peu.",
                        "Incorporez le beurre fondu et mélangez bien.",
                        "Laissez reposer 10 minutes si possible.",
                        "Faites cuire dans une poêle chaude légèrement beurrée, 1 min de chaque côté."
                ),
                android.R.drawable.ic_menu_gallery,
                true,
                false
        ));

        recipes.add(new Recipe(
                "s3",
                "Cookies aux Pépites de Chocolat",
                "Snacks sucrés",
                "15 min",
                "10 min",
                8,
                "Facile",
                "Des cookies croustillants à l'extérieur et fondants à l'intérieur.",
                Arrays.asList("200g de farine", "100g de beurre mou", "100g de sucre roux", "1 œuf", "100g de pépites de chocolat", "1 c. à café de levure"),
                Arrays.asList(
                        "Préchauffez le four à 180°C.",
                        "Mélangez le beurre mou et le sucre roux jusqu'à obtenir une texture crémeuse.",
                        "Ajoutez l'œuf, puis incorporez la farine, la levure et les pépites de chocolat.",
                        "Formez des petites boules de pâte et espacez-les sur une plaque de cuisson.",
                        "Enfournez pour 10 à 12 minutes jusqu'à ce qu'ils soient dorés."
                ),
                android.R.drawable.ic_menu_gallery,
                true,
                false
        ));

        recipes.add(new Recipe(
                "s4",
                "Brownie Fondant au Chocolat",
                "Snacks sucrés",
                "10 min",
                "20 min",
                6,
                "Facile",
                "Un brownie ultra fondant qui ravira tous les amateurs de chocolat.",
                Arrays.asList("200g de chocolat noir", "150g de beurre", "150g de sucre", "3 œufs", "80g de farine", "50g de noix concassées"),
                Arrays.asList(
                        "Préchauffez le four à 180°C.",
                        "Faites fondre le chocolat et le beurre ensemble au bain-marie ou au micro-ondes.",
                        "Ajoutez le sucre et les œufs un par un en mélangeant bien.",
                        "Incorporez la farine et les noix concassées.",
                        "Versez dans un moule rectangulaire et enfournez pour 20 minutes."
                ),
                android.R.drawable.ic_menu_gallery,
                true,
                false
        ));

        // 2. Snacks salés
        recipes.add(new Recipe(
                "sal1",
                "Mini Pizzas Maison",
                "Snacks salés",
                "15 min",
                "12 min",
                4,
                "Facile",
                "De délicieuses mini pizzas prêtes en un rien de temps pour l'apéro ou un encas.",
                Arrays.asList("1 pâte à pizza", "200ml de coulis de tomate", "150g de mozzarella râpée", "Quelques tranches de chorizo ou jambon", "Herbes de Provence"),
                Arrays.asList(
                        "Préchauffez le four à 200°C.",
                        "Découpez des cercles dans la pâte à pizza à l'aide d'un verre ou d'un emporte-pièce.",
                        "Garnissez chaque mini pizza de coulis de tomate, de mozzarella et de garniture.",
                        "Saupoudrez d'herbes de Provence.",
                        "Enfournez pour 10 à 12 minutes jusqu'à ce que le fromage soit bien fondu."
                ),
                android.R.drawable.ic_menu_gallery,
                true,
                true
        ));

        recipes.add(new Recipe(
                "sal2",
                "Croque-Monsieur Gourmand",
                "Snacks salés",
                "5 min",
                "8 min",
                2,
                "Facile",
                "Le grand classique croustillant et filant au fromage.",
                Arrays.asList("4 tranches de pain de mie", "2 tranches de jambon blanc", "100g de fromage râpé (Emmental)", "20g de beurre", "1 c. à soupe de béchamel (facultatif)"),
                Arrays.asList(
                        "Beurrez l'extérieur des tranches de pain de mie.",
                        "Placez une tranche de jambon et une belle poignée de fromage entre deux tranches de pain.",
                        "Faites chauffer dans une poêle à feu moyen ou dans un appareil à croque-monsieur.",
                        "Laissez dorer 3 à 4 minutes de chaque côté jusqu'à ce que le fromage soit bien fondu."
                ),
                android.R.drawable.ic_menu_gallery,
                true,
                true
        ));

        recipes.add(new Recipe(
                "sal3",
                "Tacos Croustillants au Poulet",
                "Snacks salés",
                "15 min",
                "10 min",
                3,
                "Moyenne",
                "Des petits tacos savoureux garnis de poulet épicé et de crudités.",
                Arrays.asList("6 petites tortillas de maïs", "200g de blancs de poulet émincés", "1 épice à fajitas", "1 avocat", "Tomates cerises", "Salade verte"),
                Arrays.asList(
                        "Faites revenir les émincés de poulet avec les épices à fajitas dans une poêle.",
                        "Préparez la garniture en coupant l'avocat et les tomates cerises en dés.",
                        "Chauffez les tortillas quelques secondes à la poêle.",
                        "Garnissez les tacos de poulet, de salade et de crudités.",
                        "Servez chaud avec une sauce au yaourt."
                ),
                android.R.drawable.ic_menu_gallery,
                false,
                true
        ));

        // 3. Salades
        recipes.add(new Recipe(
                "salad1",
                "Salade César Fraîche",
                "Salades",
                "15 min",
                "5 min",
                2,
                "Facile",
                "Une salade fraîche et croquante avec sa sauce César onctueuse.",
                Arrays.asList("1 romaine ou salade croquante", "1 blanc de poulet grillé", "50g de croûtons", "30g de parmesan râpé", "Sauce César"),
                Arrays.asList(
                        "Lavez et coupez la salade en morceaux.",
                        "Faites griller le blanc de poulet à la poêle puis coupez-le en lamelles.",
                        "Ajoutez les croûtons et les copeaux de parmesan.",
                        "Nappez de sauce César juste avant de servir et mélangez bien."
                ),
                android.R.drawable.ic_menu_gallery,
                true,
                true
        ));

        recipes.add(new Recipe(
                "salad2",
                "Salade Grecque Authentique",
                "Salades",
                "10 min",
                "0 min",
                3,
                "Facile",
                "Une explosion de saveurs méditerranéennes avec tomates, feta et olives.",
                Arrays.asList("3 tomates mûres", "1 concombre", "1 oignon rouge", "150g de feta", "Olives noires", "Huile d'olive, origan, sel"),
                Arrays.asList(
                        "Coupez les tomates et le concombre en morceaux réguliers.",
                        "Émincez finement l'oignon rouge.",
                        "Ajoutez les olives noires et les cubes de feta par-dessus.",
                        "Assaisonnez généreusement avec de l'huile d'olive, du sel et de l'origan."
                ),
                android.R.drawable.ic_menu_gallery,
                false,
                true
        ));

        // 4. Healthy
        recipes.add(new Recipe(
                "h1",
                "Smoothie Bowl Fruits Rouges & Banane",
                "Healthy",
                "5 min",
                "0 min",
                1,
                "Facile",
                "Un bol vitaminé, coloré et plein d'énergie pour bien commencer la journée.",
                Arrays.asList("1 banane congelée", "100g de fruits rouges surgelés", "100ml de lait d'amande", "Graines de chia", "Quelques amandes"),
                Arrays.asList(
                        "Placez la banane, les fruits rouges et le lait d'amande dans un blender.",
                        "Mixez jusqu'à obtenir une texture onctueuse et épaisse.",
                        "Versez dans un bol et décorez avec des graines de chia et des amandes.",
                        "Dégustez immédiatement à la cuillère."
                ),
                android.R.drawable.ic_menu_gallery,
                true,
                true
        ));

        recipes.add(new Recipe(
                "h2",
                "Pancakes Healthy à l'Avoine",
                "Healthy",
                "10 min",
                "5 min",
                2,
                "Facile",
                "Des pancakes protéinés sans farine blanche, parfaits pour se faire plaisir sainement.",
                Arrays.asList("1 banane mûre écrasée", "50g de flocons d'avoine", "1 œuf", "1 filet de lait", "1 pincée de cannelle"),
                Arrays.asList(
                        "Écrasez la banane dans un bol à l'aide d'une fourchette.",
                        "Ajoutez l'œuf, les flocons d'avoine, le lait et la cannelle.",
                        "Mélangez bien le tout.",
                        "Faites cuire des petits cercles de pâte dans une poêle antiadhésive chaude, 2 min de chaque côté."
                ),
                android.R.drawable.ic_menu_gallery,
                false,
                true
        ));

        // 5. Fast & Easy
        recipes.add(new Recipe(
                "fe1",
                "Omelette Express au Fromage",
                "Fast & Easy",
                "3 min",
                "5 min",
                1,
                "Facile",
                "Une omelette rapide, baveuse et savoureuse avec du fromage fondant.",
                Arrays.asList("2 œufs", "30g de gruyère râpé", "1 noisette de beurre", "Sel et poivre"),
                Arrays.asList(
                        "Battez les œufs dans un bol avec du sel et du poivre.",
                        "Faites fondre le beurre dans une poêle chaude.",
                        "Versez les œufs battus et laissez cuire à feu moyen.",
                        "Ajoutez le fromage râpé au centre avant que les œufs ne soient totalement pris.",
                        "Pliez l'omelette en deux et servez."
                ),
                android.R.drawable.ic_menu_gallery,
                true,
                true
        ));

        return recipes;
    }
}
