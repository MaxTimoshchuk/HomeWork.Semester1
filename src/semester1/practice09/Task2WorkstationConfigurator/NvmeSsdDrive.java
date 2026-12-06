package semester1.practice09.Task2WorkstationConfigurator;

    public class NvmeSsdDrive extends AbstractHardwareComponent {
        private final int capacityGb;
        private final int readSpeedMbSec;
        private final int[] speedSamples;

        public NvmeSsdDrive(String modelName, double priceUah, int capacityGb,
                            int readSpeedMbSec, int[] speedSamples) {
            super(modelName, priceUah);
            this.capacityGb = capacityGb;
            this.readSpeedMbSec = readSpeedMbSec;
            this.speedSamples = (speedSamples != null) ? speedSamples.clone() : new int[0];
        }

        public int[] getSpeedSamples() {
            return speedSamples.clone();
        }

        @Override
        public int getPowerWatts() {
            return 12;
        }

        @Override
        public double getBenchmarkScore() {
            return readSpeedMbSec * 0.25;
        }

        @Override
        public String getCategory() {
            return "NVMe SSD";
        }
    }
