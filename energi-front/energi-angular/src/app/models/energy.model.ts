
export interface EnergyData {
  country: {
    name: string;
  };
  energyType: {
    name: string;
  };
  year: {
    year: number;
  };
  production: number;
  consumption: number;
  capacity: number;
  sharePercentage: number;
}