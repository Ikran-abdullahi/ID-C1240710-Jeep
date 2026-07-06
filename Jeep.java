import java.util.Scanner;

public class jeep {
    static Scanner input = new Scanner(System.in);
    static boolean barnaamijkuOrod = true;
    static double haraagaJeeb = 1000;
    static String pinSaxah = "1234";

    static String[] bangiyadaArray = {"Premier Bank", "IBS Bank", "Salaam Somali Bank"};
    static String[] warbixinArray = {
            "Last Action: Lacag Dirid ($50)",
            "Wareejintii u dambaysay: Dhismay kaar ($2)",
            "Iibsashadii u dambeysay: Somnet Internet ($10)"
    };

    public static void main(String[] args) {
        while (barnaamijkuOrod) {
            System.out.println("        -  JEEB -          ");
            System.out.println();
            System.out.println("garaac Code *810#: ");

            String ussdCode = input.next();

            if (!ussdCode.equals("*810#")) {
                System.out.println("\n[ERROR] Code-kan ma jiro. Fadlan garaac *810#.\n");
                continue;
            }

            if (geliIyoHubiPin()) {
                maamulMenuAasaasiAh();
            }
        }
    }

    public static boolean geliIyoHubiPin() {
        int fursadaha = 3;
        while (fursadaha > 0) {
            System.out.print("\nFadlan geli PIN-kaaga sirta ah : ");
            String pinLaGaliyay = input.next();

            if (pinLaGaliyay.equals(pinSaxah)) {
                System.out.println("\n[SUCCESS] PIN-ka waa sax. Soo dhawaaw!");
                return true;
            } else {
                fursadaha--;
                System.out.println("[X] PIN-ka aad gelisay waa khaldan yahay!");
                if (fursadaha > 0) {
                    System.out.println("-> Waxaa kuu haray " + fursadaha + " fursadood.");
                } else {
                    System.out.println("[X] Waad gubtay fursadihii PIN-ka! Isku day mar kale.\n");
                }
            }
        }
        return false;
    }

    public static void maamulMenuAasaasiAh() {
        boolean menuJeep = true;

        while (menuJeep) {
            System.out.println("\n             JEEB               ");
            System.out.println("1. Itus Haraaga");
            System.out.println("2. Kaarka hadalka");
            System.out.println("3. Kaarka Internet");
            System.out.println("4. Lacag Dirid");
            System.out.println("5. Bixi Biil");
            System.out.println("6. Warbixin Kooban");
            System.out.println("7. Banks");
            System.out.println("8. TAAJ");
            System.out.println("9. Maareynta");
            System.out.println("0. KaBax");
            System.out.print("Dooro nambarka adeega: ");

            String doorasho = input.next();

            switch (doorasho) {
                case "1": itusHaraaga(); break;
                case "2": kaarkaHadalka(); break;
                case "3": kaarkaInternet(); break;
                case "4": lacagDirid(); break;
                case "5": bixiBiil(); break;
                case "6": muujiWarbixinKooban(); break;
                case "7": maamulBangiyada(); break;
                case "8": adeegaTaaj(); break;
                case "9":
                    boolean maareynOrod = maareyntaAdeeg();
                    if (!maareynOrod) menuJeep = false;
                    break;
                case "0":
                    System.out.println("\nWaad ku mahadsan tahay isticmaalka Somnet Jeeb.");
                    menuJeep = false;
                    barnaamijkuOrod = false;
                    break;
                default:
                    System.out.println(" Doorasho khaldan! Fadlan isku day markale.");
                    break;
            }
        }
    }

    public static void itusHaraaga() {
        System.out.println("\n          ITUS HARAAGA           ");
        double haraagaGg = Math.round(haraagaJeeb * 100.0) / 100.0;
        System.out.println("Haraagaaga Jeeb waa: $" + haraagaGg);
        System.out.println("00. Noqo");
        System.out.print("Dooro: ");
        input.next();
    }

    public static void kaarkaHadalka() {
        System.out.println("\n          KAARKA HADALKA         ");
        System.out.println("1. Ku shubo Kaarka");
        System.out.println("2. U wareeji qof kale");
        System.out.println("00. Noqo");
        System.out.print("Dooro: ");
        String kaarkahadalka = input.next();

        if (kaarkahadalka.equals("1")) {
            System.out.print("Geli lacagta aad ku shubanayso ($): ");
            double kuShubo = input.nextDouble();
            if (kuShubo <= haraagaJeeb && xaqiijiAdeeg()) {
                haraagaJeeb -= kuShubo;
                System.out.println("\n[SUCCESS] Waxaad ku shubatay $" + kuShubo + " oo kaarka hadalka ah.");
            } else {
                System.out.println("\n[ERROR] Fashil baa ku yimid adeegga!");
            }
        } else if (kaarkahadalka.equals("2")) {
            System.out.print("Geli lambarka loo wareejinayo kaarka: ");
            String lamberkaKaarka = input.next();
            System.out.print("Geli lacagta kaarka ($): ");
            double kuWareeji = input.nextDouble();
            if (kuWareeji <= haraagaJeeb && xaqiijiAdeeg()) {
                haraagaJeeb -= kuWareeji;
                System.out.println("\n[SUCCESS] Waxaad $" + kuWareeji + " oo kaar ah u wareejisay " + lamberkaKaarka);
            } else {
                System.out.println("\n[ERROR] Fashil baa ku yimid adeegga!");
            }
        }
    }

    public static void kaarkaInternet() {
        System.out.println("\n          KAARKA INTERNET         ");
        System.out.println("1. Xirmo Maalinle ($0.50)");
        System.out.println("2. Xirmo Todobaadle ($2.00)");
        System.out.println("3. Xirmo Billaha ah ($10.00)");
        System.out.println("00. Noqo");
        System.out.print("Dooro: ");
        String internet = input.next();

        double qiimoXirmo = 0;
        String magacXirmo = "";

        if (internet.equals("1")) {
            qiimoXirmo = 0.50;
            magacXirmo = "Maalinle ah";
        } else if (internet.equals("2")) {
            qiimoXirmo = 2.00;
            magacXirmo = "Todobaadle ah";
        } else if (internet.equals("3")) {
            qiimoXirmo = 10.00;
            magacXirmo = "Billaha ah";
        }

        if (qiimoXirmo > 0) {
            if (qiimoXirmo <= haraagaJeeb && xaqiijiAdeeg()) {
                haraagaJeeb -= qiimoXirmo;
                System.out.println("\n[SUCCESS] Waxaad ku shubatay Xirmo " + magacXirmo);
            } else {
                System.out.println("\n[ERROR] Haraagaaga  kuma filna ama waad haysatay!");
            }
        }
    }

    public static void lacagDirid() {
        System.out.println("\n           LACAG DIRID           ");
        System.out.print("Geli lambarka lacagta loo dirayo: ");
        String num = input.next();
        System.out.print("Geli lacagta ($): ");
        double lacag = input.nextDouble();

        if (lacag <= haraagaJeeb && xaqiijiAdeeg()) {
            haraagaJeeb -= lacag;
            int refNumber = (int) (Math.random() * 90000) + 10000;
            System.out.println("\n[SUCCESS]: $" + lacag + " waxaa loo diray " + num + ". Ref: " + refNumber);
        } else {
            System.out.println("\n[ERROR] Fashil baa ku yimid lacag dirista!");
        }
        System.out.println("00. Noqo");
        System.out.print("Dooro: ");
        input.next();
    }

    public static void bixiBiil() {
        System.out.println("\n             BIXI BIIL             ");
        System.out.println("1. Biilka Korontada / Biyaha");
        System.out.println("2. Internet Biil (Somnet WiFi)");
        System.out.println("3. Ganacsi (Merchant ID)");
        System.out.println("00. Noqo");
        System.out.print("Dooro: ");
        String biil = input.next();

        if (biil.equals("1") || biil.equals("2")) {
            System.out.print("Geli Account Number-ka Biilka: ");
            String accNum = input.next();
            System.out.print("Geli lacagta Biilka ($): ");
            double biilLacag = input.nextDouble();
            if (biilLacag <= haraagaJeeb && xaqiijiAdeeg()) {
                haraagaJeeb -= biilLacag;
                System.out.println("\n[SUCCESS] Biilka dhan $" + biilLacag + " waa la bixiyay.");
            } else {
                System.out.println("\n[ERROR] Fashil baa ku yimid bixinta biilka!");
            }
        } else if (biil.equals("3")) {
            System.out.print("Geli Merchant ID-ga Ganacsiga: ");
            String merchant = input.next();
            System.out.print("Geli Lacagta ($): ");
            double mJanag = input.nextDouble();
            if (mJanag <= haraagaJeeb && xaqiijiAdeeg()) {
                haraagaJeeb -= mJanag;
                System.out.println("\n[SUCCESS] $" + mJanag + " waxaa lagu bixiyay ganacsiga " + merchant);
            } else {
                System.out.println("\n[ERROR] Fashil baa ku yimid bixinta ganacsiga!");
            }
        }
    }

    public static void muujiWarbixinKooban() {
        System.out.println("\n          Warbixin Kooban         ");
        for (int i = 0; i < warbixinArray.length; i++) {
            System.out.println((i + 1) + ". " + warbixinArray[i]);
        }
        System.out.println("00. Noqo");
        System.out.print("Dooro: ");
        input.next();
    }

    public static void maamulBangiyada() {
        System.out.println("\n               Banks              ");
        for (int i = 0; i < bangiyadaArray.length; i++) {
            System.out.println((i + 1) + ". " + bangiyadaArray[i]);
        }
        System.out.println("00. Noqo");
        System.out.print("Dooro bank-ga: ");
        String bank = input.next();

        if (bank.equals("1") || bank.equals("2") || bank.equals("3")) {
            System.out.println("1. Ka wareeji Bank oo u wareeji JEEB");
            System.out.println("2. Ka wareeji JEEB oo u wareeji Bank");
            System.out.print("Dooro: ");
            String bankAction = input.next();
            System.out.print("Geli lacagta ($): ");
            double bankLacag = input.nextDouble();
            if (bankAction.equals("2") && bankLacag <= haraagaJeeb) {
                haraagaJeeb -= bankLacag;
                System.out.println("\n[SUCCESS] $" + bankLacag + " waxaa loo wareejiyay Bank-ga.");
            } else if (bankAction.equals("1")) {
                haraagaJeeb += bankLacag;
                System.out.println("\n[SUCCESS] $" + bankLacag + " ayaa ka timid Bank-ga kuna soo dhacday Jeeb.");
            } else {
                System.out.println("\n[ERROR] Isku daygu wuu fashilmay.");
            }
        }
    }

    public static void adeegaTaaj() {
        System.out.println("\n              TAAJ               ");
        System.out.println("1. Gudaha (Xawaalad)");
        System.out.println("2. Dibadda");
        System.out.println("00. Noqo");
        System.out.print("Dooro: ");
        String taaj = input.next();
        if (taaj.equals("1") || taaj.equals("2")) {
            System.out.print("Geli Magaca Qaataha: ");
            input.nextLine();
            String magacaQaataha = input.nextLine();

            System.out.print("Geli Lacagta la dirayo ($): ");
            double taajLacag = input.nextDouble();
            if (taajLacag <= haraagaJeeb && xaqiijiAdeeg()) {
                haraagaJeeb -= taajLacag;
                int mtcn = (int) (Math.random() * 899999) + 100000;
                System.out.println("\n[SUCCESS] Lacagta TAAJ waxaa loo diray " + magacaQaataha + ", MTCN-kaaga waa: " + mtcn);
            } else {
                System.out.println("\n[ERROR] Haraagaagu kuguma filna ama waad diiday.");
            }
        }
    }

    public static boolean maareyntaAdeeg() {
        boolean maareyntaMenu = true;
        while (maareyntaMenu) {
            System.out.println("\n            Maareynta            ");
            System.out.println("1. Bedel lambarka sirta ah");
            System.out.println("2. Bedel Luqadda");
            System.out.println("3. Wargelin Mobile Lumay");
            System.out.println("4. Lacag Xirasho");
            System.out.println("5. U celi lacag qaldantay");
            System.out.println("00. Noqo");
            System.out.println("0. KaBax");
            System.out.print("Dooro nambarka adeega: ");

            String maareynDooro = input.next();

            if (maareynDooro.equals("1")) {
                System.out.print("Geli PIN-kaaga Cusub (4 lambar): ");
                String pinCusub = input.next();

                if (hubiPinKaliyaTiro(pinCusub)) {
                    pinSaxah = pinCusub;
                    System.out.println("\n[SUCCESS] PIN-kaaga si guul leh ayaa loo baddelay!");
                    maareyntaMenu = false;
                } else {
                    System.out.println("\n[ERROR] PIN-ka waa inuu ahaadaa 4 nambar oo kaliya!");
                }
            } else if (maareynDooro.equals("2")) {
                System.out.println("\n[SUCCESS] Luqadda waxaa loo bedelay English/Somali.");
                maareyntaMenu = false;
            } else if (maareynDooro.equals("3")) {
                System.out.println("\n[SUCCESS] Wargelinta teleefanka lumay waa la diiwangeliyay.");
                maareyntaMenu = false;
            } else if (maareynDooro.equals("4")) {
                System.out.println("\n[SUCCESS] Koontadaada lacag xirashadeeda waa la codsaday.");
                maareyntaMenu = false;
            } else if (maareynDooro.equals("5")) {
                System.out.println("\n[SUCCESS] Codsiga soo celinta lacagta qaldantay waa la gudbiyay.");
                maareyntaMenu = false;
            } else if (maareynDooro.equals("00")) {
                maareyntaMenu = false;
            } else if (maareynDooro.equals("0")) {
                System.out.println("\nWaad ku mahadsan tahay isticmaalka Somnet Jeeb.");
                barnaamijkuOrod = false;
                return false;
            } else {
                System.out.println(" Doorasho khaldan! Fadlan isku day markale.");
            }
        }
        return true;
    }

    public static boolean hubiPinKaliyaTiro(String pin) {
        if (pin.length() != 4) {
            return false;
        }
        for (int i = 0; i < pin.length(); i++) {
            char xaraf = pin.charAt(i);
            if (!Character.isDigit(xaraf)) {
                return false;
            }
        }
        return true;
    }

    public static boolean xaqiijiAdeeg() {
        char goaan;
        do {
            System.out.print("Ma hubtaa inaad fuliso adeegan? (Y/N): ");
            goaan = input.next().toUpperCase().charAt(0);
            if (goaan != 'Y' && goaan != 'N') {
                System.out.println("Fadlan dooro kaliya Y ama N.");
            }
        } while (goaan != 'Y' && goaan != 'N');

        return goaan == 'Y';
    }
}