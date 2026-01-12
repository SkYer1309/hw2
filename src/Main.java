public class Main {
    public static void main(String[] args) {
        System.out.println("Задача № 1:");
            var dog = 8.0;
            var cat = 3.6;
            var paper = 763789;
            System.out.println("dog     = " + dog);
            System.out.println("cat     = " + cat);
            System.out.println("paper   = " + paper);
            System.out.println();

        System.out.println("Задача № 2:");
        dog = dog +4;
        cat = cat +4;
        paper = paper +4 ;
        System.out.println("dog     = " + dog);
        System.out.println("cat     = " + cat);
        System.out.println("paper   = " + paper);
        System.out.println();

        System.out.println("Задача № 3:");
        dog = dog -3.5;
        cat = cat -1.6;
        paper = paper -7639;
        System.out.println("dog     = " + dog);
        System.out.println("cat     = " + cat);
        System.out.println("paper   = " + paper);
        System.out.println();

        System.out.println("Задача № 4:");
        var friend = 19;
        System.out.println("friend = "+friend);
        friend = friend +2;
        System.out.println("friend = "+friend);
        friend = friend /7;
        System.out.println("friend = "+friend);
        System.out.println();

        System.out.println("Задача № 5:");
        var frog = 3.5;
        System.out.println("frog = "+frog);
        frog = frog *10;
        System.out.println("frog = "+frog);
        frog = frog /3.5;
        System.out.println("frog = "+frog);
        frog = frog +4;
        System.out.println("frog = "+frog);
        System.out.println();

        System.out.println("Задача № 6:");
        var Boxer1 = 78.2;
        var Boxer2 = 82.7;
        System.out.println("масса Боксёр1 = "+Boxer1+" кг");
        System.out.println("масса Боксёр2 = "+Boxer2+" кг");
        var TotalWeight= Boxer1+Boxer2;
        System.out.println("Общая масса двух бойцов -  "+TotalWeight+" кг");
        var DifferenceWeight= Boxer2-Boxer1;
        System.out.println("Разница в массе двух бойцов -  "+DifferenceWeight+" кг");
        System.out.println();

        System.out.println("Задача № 7:");
        var remainder = Boxer2 % Boxer1;
        System.out.println("Остаток от деления между двумя весами бойцов -  "+remainder+" кг");
        System.out.println();

        System.out.println("Задача № 8:");
        var TotalWorkingHours = 640;
        var WorkingHours = 8;
        var TotalEmployees = TotalWorkingHours / WorkingHours;
        System.out.println("Всего работников в компании - "+TotalEmployees+" человек");
        var TotalEmployees2 = TotalEmployees+94;
        var TotalWorkingHours2 = TotalEmployees2 * WorkingHours;
        System.out.println("Если в компании работает "+TotalEmployees2+" человек, то всего "+TotalWorkingHours2+
                " часов работы может быть поделено между сотрудниками" );

    }
    }
