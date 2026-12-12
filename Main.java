
public class Main {

	public static void main(String[] args) {
		Player alpha = new Player("Alpha", 100, 1, 0, 5);
		Player beta = new Player("Beta", 80, 2, 150, 10);
		Enemy goblin = new Enemy("Goblin", 10, 1, 10, 10);
		alpha.gainXp(1000);
		alpha.levelUp();
		goblin.attack(alpha);
		alpha.attack(goblin);
		alpha.playerStats();
		beta.playerStats();
		goblin.enemyStats();

	}
}

//Player's class
class Player {
	String name;
	double hp;
	int level;
	int xp;
	double damage;

	Player(String name, double hp, int level, int xp, double damage) {
		this.name = name;
		this.hp = hp;
		this.level = level;
		this.xp = xp;
		this.damage = damage;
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

	boolean isAlive() {
		if (hp <= 0) {
			return false;
		} else {
			return true;
		}
	}

	void death() {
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
		System.out.println(target.name + " took " + damage + " damage!");
	}

	void takeDamage(double damage) {
		hp = hp - damage;
		if (hp < 0) {
			hp = 0;
		}
		death();
	}

	boolean isAlive() {
		if (hp <= 0) {
			return false;
		} else {
			return true;
		}
	}

	void death() {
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
