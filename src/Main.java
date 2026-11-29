public class Main {
    public static void main(String[] args) {
        IO.println("=== 1. ทดสอบสร้างตัวละครและสถานะเริ่มต้น ===");
        Character hero = new Character(1, 100);
        Character monster = new Character(2, 80);

        IO.println("Hero -> Level: " + hero.Level() + " | HP: " + hero.NowHp() + "/" + hero.MaxHp()
                + " | Mana: " + hero.NowMana() + "/" + hero.MaxMana()
                + " | RunSpeed: " + hero.RunSpeedNow());

        IO.println("Monster -> Level: " + monster.Level() + " | HP: " + monster.NowHp() + "/" + monster.MaxHp()
                + " | Mana: " + monster.NowMana() + "/" + monster.MaxMana()
                + " | RunSpeed: " + monster.RunSpeedNow());

        IO.println("\n=== 2. ทดสอบอัปเลเวลตัวละคร ===");
        hero.levelUp();
        IO.println("Hero (หลังอัปเป็น Lv." + hero.Level() + ") -> HP: " + hero.NowHp() + "/" + hero.MaxHp()
                + " | Mana: " + hero.NowMana() + "/" + hero.MaxMana()
                + " | MaxSpeed: " + hero.maxSpeed());

        IO.println("\n=== 3. ทดสอบสวมใส่และอัปเลเวลดาบ/โล่ + เช็กความเร็ว ===");
        Sword excalibur = new Sword(50, 1);
        Shield aegis = new Shield(20, 1);

        hero.equipSword(excalibur);
        IO.println("Hero ใส่ดาบ (Lv." + excalibur.levelOfSword() + ") -> Damage: " + hero.totalDamage()
                + " | RunSpeed: " + hero.RunSpeedNow());

        hero.equipShield(aegis);
        IO.println("Hero ใส่ดาบ (Lv." + excalibur.levelOfSword() + ") + โล่ (Lv." + aegis.levelOfShield() + ")"
                + " -> Damage: " + hero.totalDamage() + " | Shield: " + hero.totalShield()
                + " | RunSpeed: " + hero.RunSpeedNow());

        excalibur.levelUpSword();
        aegis.levelUpShield();
        IO.println("อัปเลเวลดาบ (Lv." + excalibur.levelOfSword() + ") และโล่ (Lv." + aegis.levelOfShield() + ")"
                + " -> Damage: " + hero.totalDamage() + " | Shield: " + hero.totalShield()
                + " | RunSpeed: " + hero.RunSpeedNow());

        IO.println("\n=== 4. ทดสอบการต่อสู้ (โจมตี / ป้องกัน / เลือดไม่ติดลบ) ===");
        Shield woodenShield = new Shield(10, 1);
        monster.equipShield(woodenShield);
        IO.println("Monster ใส่โล่ (Lv." + woodenShield.levelOfShield() + ") -> พลังป้องกัน: " + monster.totalShield()
                + " | HP ก่อนโดนตี: " + monster.NowHp());

        hero.attack(monster);
        IO.println("Hero โจมตี Monster ครั้งที่ 1 -> Monster HP เหลือ: " + monster.NowHp());

        hero.attack(monster);
        IO.println("Hero โจมตี Monster ครั้งที่ 2 -> Monster HP เหลือ: " + monster.NowHp());

        hero.attack(monster);
        IO.println("Hero โจมตี Monster ครั้งที่ 3 (เช็กกัน HP ติดลบ) -> Monster HP เหลือ: " + monster.NowHp());

        IO.println("\n=== 5. ทดสอบกรณีโล่กันดาเมจได้หมด (เลือดต้องไม่เพิ่ม) ===");
        Sword weakSword = new Sword(5, 1);
        monster.equipSword(weakSword);
        IO.println("Hero HP ก่อนโดนตีเบาๆ: " + hero.NowHp() + " (โล่ Hero กันได้: " + hero.totalShield() + ")");
        monster.attack(hero);
        IO.println("Hero HP หลังโดนตีเบาๆ (ดาบ Lv." + weakSword.levelOfSword() + " ดาเมจ: " + monster.totalDamage() + "): " + hero.NowHp());
    }
}