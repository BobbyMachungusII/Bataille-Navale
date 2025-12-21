    package navalBattle.controller;

    import navalBattle.model.grid.Direction;
    import navalBattle.model.obstacles.Obstacle;
    import navalBattle.model.obstacles.ObstacleType;
    import navalBattle.model.Position;
    import navalBattle.model.grid.Grid;
    import navalBattle.model.grid.GridObserver;
    import navalBattle.model.players.Computer;
    import navalBattle.model.players.Human;
    import navalBattle.model.players.HumanObserver;
    import navalBattle.model.players.iaStrategy.RandStrat;
    import navalBattle.model.players.iaStrategy.SmartStrat;
    import navalBattle.model.obstacles.ship.ShipFactory;
    import navalBattle.model.tools.*;
    import navalBattle.model.obstacles.traps.BlackHole;

    import java.util.Hashtable;

    public class GameControllerClassic {
        private Human _j1;
        private Computer _j2;
        public GameControllerClassic() {
        }
        public boolean humanAttack(Position p)
        {
            return _j1.useTool(_j2, p);
        }
        public void computerAttack()
        {
            _j2.useTool(_j1, null);
        }
        public void playerSetTool(Tool t)
        {
            _j1.setCurrentTool(t);
        }
        public int getLengthGrid(int player)
        {
            switch (player)
            {
                case 1-> {
                return _j1.getLengthGrid();
            }
                case 2-> {
                return _j2.getLengthGrid();
            }
                default -> {
                return -1;
            }
            }
        }
        public int getWidthGrid(int player)
        {
            switch (player)
            {
                case 1-> {
                    return _j1.getWidthGrid();
                }
                case 2-> {
                    return _j2.getWidthGrid();
                }
                default -> {
                    return -1;
                }
            }
        }
        public ObstacleType getObsTypePos(int player, Position p)
        {
            switch (player)
            {
                case 1-> {
                    return _j1.getObsTypePos(p);
                }
                case 2-> {
                    return _j2.getObsTypePos(p);
                }
                default -> {
                    return null;
                }
            }
        }
        public int getNbTool(int player, ToolType t)
        {
            switch (player)
            {
                case 1 -> {
                    return _j1.getNbTool(t);
                }
                case 2 -> {
                    return _j2.getNbTool(t);
                }
                default -> {return -1;}
            }
        }
        public void setUpGame(int gridSize, boolean obsRandom, boolean islandMode, boolean islandSize, boolean iaSmart)
        {
            Hashtable<ToolType,Integer> toolsJ1 = new Hashtable<>();
            toolsJ1.put(ToolType.TORPEDO,-1);

            Hashtable<ToolType,Integer> toolsJ2 = new Hashtable<>();
            toolsJ2.put(ToolType.TORPEDO,-1);

            if(islandMode)
            {
                toolsJ1.put(ToolType.BOMB,0);
                toolsJ1.put(ToolType.SONAR,0);
                toolsJ2.put(ToolType.BOMB,0);
                toolsJ2.put(ToolType.SONAR,0);
            }
            else
            {
                toolsJ1.put(ToolType.BOMB,1);
                toolsJ1.put(ToolType.SONAR,1);
                toolsJ2.put(ToolType.BOMB,1);
                toolsJ2.put(ToolType.SONAR,1);
            }

            Grid gridJ1 = new Grid(gridSize, gridSize, islandMode, islandSize);
            Grid gridJ2 = new Grid(gridSize, gridSize, islandMode, islandSize);
            if (obsRandom)
            {
                addRandObs(gridJ1);
            }
            addRandObs(gridJ2);
            _j1 = new Human(gridJ1, toolsJ1);
            if(iaSmart) {
                _j2 = new Computer(gridJ2, toolsJ2, new SmartStrat(gridSize,gridSize));
            }
            else {
                _j2 = new Computer(gridJ2, toolsJ2, new RandStrat(gridSize,gridSize));
            }
        }
        private void addRandObs(Grid g)
        {
            g.addObsRand(ShipFactory.createAirCraftCarrier());
            g.addObsRand(ShipFactory.createDestroyer());
            g.addObsRand(ShipFactory.createCruiser());
            g.addObsRand(ShipFactory.createSubmarine());
            g.addObsRand(ShipFactory.createTorpedo());
            g.addObsRand(new BlackHole(1,1));
        }
        public void addObsRand(Obstacle obs)
        {
            _j1.addObsRand(obs);
        }
        public boolean onePlayerLoose()
        {
            return _j1.isDead() || _j2.isDead();
        }
        public int whoWin()
        {
            if(_j1.isDead())
            {
                return 2;
            }
            else {
                return 1;
            }
        }
        public boolean addShipAtPosition(Obstacle obs, Position p, Direction dir)
        {
            return _j1.addObs(obs,p,dir);
        }
        public void addGridObserver(int player, GridObserver obs)
        {
            switch (player)
            {
                case 1 -> _j1.addGridObserver(obs);
                case 2 -> _j2.addGridObserver(obs);
            }
        }
        public void addHumanObserver(HumanObserver obs)
        {
            _j1.addHumanObs(obs);
        }
    }