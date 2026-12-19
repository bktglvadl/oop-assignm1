package football;

    public class Match {
        private String homeTeam;
        private String awayTeam;
        private int homeGoals;
        private int awayGoals;
        private boolean isFinished;
        public Match() {}

        public Match(String homeTeam, String awayTeam, int homeGoals,
                     int awayGoals, boolean isFinished) {
            this.homeTeam = homeTeam;
            this.awayTeam = awayTeam;
            this.homeGoals = homeGoals;
            this.awayGoals = awayGoals;
            this.isFinished = isFinished;
        }

        public String getHomeTeam() {
            return homeTeam;
        }

        public String getAwayTeam() {
            return awayTeam;
        }

        public int getHomeGoals() {
            return homeGoals;
        }

        public int getAwayGoals() {
            return awayGoals;
        }

        public boolean isFinished() {
            return isFinished;
        }

        public void setHomeTeam(String homeTeam) {
            this.homeTeam = homeTeam;
        }

        public void setAwayTeam(String awayTeam) {
            this.awayTeam = awayTeam;
        }

        public void setHomeGoals(int homeGoals) {
            if (homeGoals >= 0) {
                this.homeGoals = homeGoals;
            }
        }

        public void setAwayGoals(int awayGoals) {
            if (awayGoals >= 0) {
                this.awayGoals = awayGoals;
            }
        }

        public void setFinished(boolean isFinished) {
            this.isFinished = isFinished;
        }

        public String getWinner() {
            if (this.homeGoals > this.awayGoals) {
                return this.homeTeam;
            } else if (this.awayGoals > this.homeGoals) {
                return this.awayTeam;
            } else {
                return "Draw";
            }
        }

        public void finishMatch() {
            this.isFinished = true;
        }
    }

