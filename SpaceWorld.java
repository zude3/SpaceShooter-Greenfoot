import greenfoot.*;

public class SpaceWorld extends World
{
    private int score = 0;
    private int health = 3; 
    
    private Label scoreLabel;
    private Label healthLabel;
    private ScrollingBackground scrollingBg;
    
    private boolean isGameOver = false;
    
    private int gameLevel = 1; 
    private int scoreToSpawnBoss = 1500; 
    
    private boolean bossActive = false;
    private boolean bossSpawned = false; 

    private int spawnTimer = 0;
    private int powerUpTimer = 0;
    private int meteorTimer = 0;
    
    private int baseEnemyDelay = 90;
    private int baseMeteorDelay = 90;
    public static String shipPrefix = "player";
    
    private GreenfootSound gameMusic;
    private GreenfootSound bossMusic;
    private int actCount = 0;


    public SpaceWorld()
    {    
        super(600, 800, 1); 
        scrollingBg = new ScrollingBackground("background4.jpg");
        addObject(scrollingBg, getWidth()/2, getHeight()/2);
        
        gameMusic = new GreenfootSound("Space journey.mp3");
        gameMusic.setVolume(50);
        gameMusic.playLoop();
        bossMusic = new GreenfootSound("Orbital Colossus.mp3");
        bossMusic.setVolume(60);
        prepare();
    }
    
    public void act()
    {
        if (isGameOver) return; 
    
        if (!bossSpawned && score >= scoreToSpawnBoss) {
            spawnBoss();
        }
        actCount++;
        if (!bossActive) {
            spawnEnemy();
            spawnPowerUp();
            spawnMeteor();
        }
    }

    private void prepare()
    {
        Player player = new Player();
        addObject(player, getWidth()/2, getHeight() - 100);
        
        scoreLabel = new Label("Score: " + score, 30);
        addObject(scoreLabel, 80, 30);
        
        healthLabel = new Label("Health: " + health, 30);
        addObject(healthLabel, getWidth() - 80, 30);
    }

    public void addScore(int points)
    {
        score += points;
        scoreLabel.setValue("Score: " + score);
    }

    public void updateHealthLabel(int newHealth)
    {
        health = newHealth;
        healthLabel.setValue("Health: " + health);
    }
    
    public void gameOver()
    {
    if (isGameOver) return;
    isGameOver = true;


    bossActive = false;
    bossSpawned = false;
    stopMusic();
    
    if (score > MainMenu.highScore) 
        {
            MainMenu.highScore = score; 
  
            if (UserInfo.isStorageAvailable()) {
                UserInfo myInfo = UserInfo.getMyInfo();
               if (myInfo != null) {
                   myInfo.setScore(score); 

                    myInfo.store();
                }
            }
        }
    Actor gameOverLabel = new Actor(){};
    gameOverLabel.setImage("game_over.png");
    addObject(gameOverLabel, getWidth()/2, getHeight()/2 - 100);
    
    Label finalScoreLabel = new Label("Score: " + score, 45);
    finalScoreLabel.setColor(Color.WHITE);
    addObject(finalScoreLabel, getWidth()/2, getHeight()/2 + 10);
    
    Label highScoreLabel = new Label("High Score: " + MainMenu.highScore, 45);
    highScoreLabel.setColor(Color.CYAN);
    addObject(highScoreLabel, getWidth()/2, getHeight()/2 + 60);

    addObject(new RestartButton(), getWidth()/2, getHeight()/2 + 120);
    }

    private void spawnBoss()
    {
        bossActive = true;
        bossSpawned = true; 
        
        if (gameMusic != null) {
            gameMusic.stop();
        }
        
        if (bossMusic != null) {
            bossMusic.playLoop();
        }
        
        Boss boss = new Boss(gameLevel); 
        addObject(boss, getWidth() / 2, 150);
    }
    
    public void bossDefeated()
    {
        bossActive = false;
        bossSpawned = false;
        if (bossMusic != null) {
            bossMusic.stop();
        }
        
        if (gameMusic != null) {
            gameMusic.playLoop();
        }
        addScore(500 * gameLevel);
        
        gameLevel++; 

        scoreToSpawnBoss = score + 2000; 
        
        
        addObject(new LevelUpLabel(gameLevel), getWidth()/2, getHeight()/2);
        }

    private void spawnEnemy()
    {
        spawnTimer++;

        int currentEnemyDelay = baseEnemyDelay - (gameLevel * 10);
        
        if (currentEnemyDelay < 30) {
            currentEnemyDelay = 30;
        }
        
        if (spawnTimer >= currentEnemyDelay) 
        {
            int x = Greenfoot.getRandomNumber(getWidth());
            addObject(new Enemy(), x, 0);
            spawnTimer = 0;
        }
    }
    
    private void spawnMeteor()
    {
        meteorTimer++;

        int currentMeteorDelay = baseMeteorDelay - (gameLevel * 20);
        if (currentMeteorDelay < 20) {
            currentMeteorDelay = 20;
        }

        if (meteorTimer >= currentMeteorDelay)
        {
            meteorTimer = 0;
            int x = Greenfoot.getRandomNumber(getWidth());
            addObject(new Meteor(), x, 0);
        }
    }
 
    private void spawnPowerUp()
    {
        powerUpTimer++;
        if (powerUpTimer >= 150)
        {
            int x = Greenfoot.getRandomNumber(getWidth());
            int chance = Greenfoot.getRandomNumber(100); 

            if (chance < 20) {
                addObject(new ShieldPowerUp(), x, 0);
            } 
            else if (chance < 50) {
                addObject(new HealthPack(), x, 0);
            }
            else {
                addObject(new PowerUp(), x, 0);
            }
            powerUpTimer = 0;
        }
    }
    
    public void stopMusic()
    {
        if (gameMusic != null) {
            gameMusic.stop();
        }
        if (bossMusic != null) {
            bossMusic.stop();
        }
    }
    
    public int getActCount() {
        return actCount;
    }
}