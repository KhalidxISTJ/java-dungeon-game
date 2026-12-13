
public class Main {

	public static void main(String[] args) {
		Player p1 = new Player("p1", 80, 5, 34, 15);
		Player p2 = new Player("p1", 100, 2, 45, 2);
		Enemy goblin = new Enemy("Goblin", 10, 1, 10, 10);
		System.out.println(p1.equals(p2));
	}
}

//Player's class
class Player {
	private String name;
	private double hp;
	int level;
	int xp;
	double damage;

	Player(String name, double hp, int level, int xp, double damage) {
		this.name = name;
		this.hp = hp;
		this.level = level;
		this.xp = xp;
		this.damage = damage;
		if (this.hp < 0) {
			this.hp = 0;
		}
	}

	@Override
	public boolean equals(Object other) {
		Player p = (Player) other;
		return (name.equals(p.name)) && (hp == p.hp) && (level == p.level) && (xp == p.xp) && (damage == p.damage);
	}

	String getName() {
		return name;
	}

	double getHp() {
		return hp;
	}

	void gainXp(int amount) {
		if (isAlive()) {
			xp = xp + amount;
		}
	}

	int xpToLevel() {
		int xpNeeded = level * 100;
		return xpNeeded;
	}

	void levelUp() {
		while (xpToLevel() <= xp) {
			xp = xp - xpToLevel();
			level++;
		}
	}

	void attack(Enemy enemy) {
		enemy.takeDamage(damage);
		System.out.println(enemy.name + " took " + damage + " damage!");
	}

	void takeDamage(double damage) {
		hp = hp - damage;
		if (hp < 0) {
			hp = 0;
		}
		death();
	}

	public boolean isAlive() {
		if (hp <= 0) {
			return false;
		} else {
			return true;
		}
	}

	private void death() {
		if (hp <= 0) {
			System.out.println(name + " has died!");
		}

	}

	void playerStats() {
		System.out.println("Player: " + name);
		System.out.printf("HP: %.1f %n", hp);
		System.out.println("level: " + level);
		System.out.println("XP: " + xp);
	}
}

//Enemy's class
class Enemy {
	String name;
	double hp;
	int level;
	int xpReward;
	double damage;

	Enemy(String name, double hp, int level, int xpReward, double damage) {
		this.name = name;
		this.hp = hp;
		this.level = level;
		this.xpReward = xpReward;
		this.damage = damage;
	}

	void attack(Player target) {
		target.takeDamage(damage);
		System.out.println(target.getName() + " took " + damage + " damage!");
	}

	void takeDamage(double damage) {
		hp = hp - damage;
		if (hp < 0) {
			hp = 0;
		}
		death();
	}

	public boolean isAlive() {
		if (hp <= 0) {
			return false;
		} else {
			return true;
		}
	}

	private void death() {
		if (hp <= 0) {
			System.out.println(name + " has died!");
		}
	}

	void enemyStats() {
		System.out.println("Enemy: " + name);
		System.out.printf("HP: %.1f %n", hp);
		System.out.printf("Damage: %.1f %n", damage);
		System.out.println("level: " + level);
		System.out.println("XP: " + xpReward);
	}
}
