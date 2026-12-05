Planet	"Polion"
{
	ParentBody     "Hope"
	Class          "Aquaria"
	Mass            1.18300004
	Radius          7272.19482
	InertiaMoment   0.332695425
	Oblateness      0.0068702288
	RotationPeriod  236.736
	RotationEpoch   1451545
	Obliquity       -2.74809157
	EqAscendNode    46.7175567

	AlbedoBond      0.619
	AlbedoGeom      0.36
	Brightness      1
	BrightnessReal  1

	Surface
	{
		Preset         "aquaria_arid_titan2.cfg"
		SurfStyle       0.0559
		Randomize      (-2.000, -0.046, -2.000)
		colorDistMagn   0.351
		colorDistFreq   1.08e+03
		detailScale     3.28e+04
		drivenDarkening 0
		seaLevel        0.282
		snowLevel       0.649
		tropicLatitude  0
		icecapLatitude  2
		icecapHeight    0.543
		climatePole     0.823
		climateTropic   0.562
		climateEquator  0.562
		climateSteppeMin -1
		climateSteppeMax -1
		climateForestMin -1
		climateForestMax -1
		climateGrassMin  -1
		climateGrassMax  -1
		humidity        0.153
		heightTempGrad  0.375
		beachWidth      0.00109
		tropicWidth     0.5
		mainFreq        0.858
		venusFreq       0.624
		venusMagn       0.614
		mareFreq        5.56
		mareDensity     0
		terraceProb     0.434
		erosion         0.29
		montesMagn      0.229
		montesFreq      30.5
		montesSpiky     0.771
		montesFraction  0.305
		dunesMagn       0.03
		dunesFreq       763
		dunesFraction   0.634
		hillsMagn       0.153
		hillsFreq       229
		hillsFraction   0.0534
		hills2Fraction  0.336
		riversMagn      15.3
		riversFreq      8.55
		riversSin       6
		riftsMagn       0
		riftsFreq       3.59
		riftsSin        4.77
		canyonsMagn     0.153
		canyonsFreq     7.63
		canyonsFraction 0.326
		cracksMagn      0.117
		cracksFreq      0.937
		cracksOctaves   0
		craterMagn      0.695
		craterFreq      18.2
		craterDensity   0
		craterOctaves   0
		craterRayedFactor 0
		volcanoMagn     0.693
		volcanoFreq     0.64
		volcanoDensity  0.4
		volcanoOctaves  3
		volcanoActivity 1.17
		volcanoFlows    0.493
		volcanoRadius   0.524
		volcanoTemp     1.23e+03
		lavaCoverTidal  0
		lavaCoverSun    0
		lavaCoverYoung  0
		stripeZones     1
		stripeTwist     3.5
		cycloneMagn     0.885
		cycloneFreq     1.21
		cycloneDensity  0.405
		cycloneOctaves  0
		BumpHeight      15.1
		BumpOffset      0.0375
		DiffMapAlpha   "Water"
		SpecBrightWater 0.65
		SpecBrightIce   0.85
		RoughnessWater  0.35
		RoughnessIce    0.45
		SpecularScale   1
		RoughnessBias   0.5
		Hapke           0.5
		SpotBright      1.87
		SpotWidth       0.05
		DayAmbient      0.07
	}

	Ocean
	{
		Depth           4.26
		Hapke           0
		SpotBright      2
		SpotWidth       0.05
		DayAmbient      0.07
		ModulateBright  1

		Composition
		{
			CH4       	98.8
			C2H6      	1.16
		}
	}

	Clouds
	{
		Height          29.7
		Velocity        116
		BumpHeight      2.68
		Hapke           0
		SpotBright      2
		SpotWidth       0.03
		DayAmbient      0.07
		ModulateColor  (0.516 0.444 0.115)
		ModulateBright  1.05
		Opacity         0.84
		mainFreq        0.738
		mainOctaves     10
		Coverage        0.985
		stripeZones     1
		stripeTwist     3.5
	}

	NoLava          true

	Atmosphere
	{
		Model          "Titan"
		Height          795.725647
		Density         6.16147089
		Pressure        4.49789286
		Greenhouse      17.557251
		Bright          6.72
		Opacity         0.687
		SkyLight        1.07
		Hue             -0.5
		Saturation      0.824

		Composition
		{
			N2        	75.8
			SO2       	14.7
			CO2       	8.18
			H2O       	1.28
			CO        	0.0606
			Ar        	0.00169
			Ne        	7.53e-05
			He        	4.43e-05
		}
	}

	Climate
	{
		GlobalWindSpeed  5.45
	}

	Aurora
	{
		Height         77.2
		NorthLat       53.2
		NorthLon       140
		NorthRadius    1.58e+03
		NorthWidth     566
		NorthRings     4
		NorthBright    0.3
		NorthFlashFreq 66.5
		NorthMoveSpeed 1.03
		NorthParticles 50000
		SouthLat       -32.3
		SouthLon       -43.2
		SouthRadius    1.8e+03
		SouthWidth     401
		SouthRings     3
		SouthBright    0.3
		SouthFlashFreq 67.2
		SouthMoveSpeed 1.15
		SouthParticles 50000
		TopColor    (1.000 1.000 1.000)
		BottomColor (0.000 1.000 0.000)
	}

	NoRings         true

	NoAccretionDisk true

	NoCometTail     true

	Orbit
	{
		RefPlane        "Equator"
		Period          12.8523242
		SemiMajorAxis   5.00721602
		Eccentricity    0.186088338
		Inclination     0.0122323
		AscendingNode   -41.221374
		ArgOfPericenter 0
		MeanAnomaly     0
	}
}

Moon	"Recluna"
{
	ParentBody     "Polion"
	Class          "Aquaria"
	Mass            0.00383233903
	Radius          1463.38
	InertiaMoment   0.399066538
	Oblateness     (0.007, 0.000, 0.000)
	Obliquity       1.32813977
	EqAscendNode    9.55788771
	TidalLocked     true

	AlbedoBond      0.3
	AlbedoGeom      0.36
	Brightness      1.68
	BrightnessReal  1

	Surface
	{
		Preset         "aquaria_airless_ganymede.cfg"
		SurfStyle       0.298
		Randomize      (-1.023, 1.878, -0.351)
		colorDistMagn   0.321
		colorDistFreq   1.64
		detailScale     1.72e+03
		drivenDarkening 0.695
		seaLevel        -0.496
		snowLevel       0.511
		tropicLatitude  0.0199
		icecapLatitude  0.824
		icecapHeight    1.45
		climatePole     0.756
		climateTropic   0.656
		climateEquator  0.229
		climateSteppeMin -1
		climateSteppeMax -1
		climateForestMin -1
		climateForestMax -1
		climateGrassMin  -1
		climateGrassMax  -1
		humidity        0.229
		heightTempGrad  0.275
		beachWidth      0.00134
		tropicWidth     0.519
		mainFreq        2.37
		venusFreq       1.21
		venusMagn       0
		mareFreq        0.33
		mareDensity     0.176
		terraceProb     0.121
		erosion         0.0687
		montesMagn      0.0644
		montesFreq      0
		montesSpiky     0
		montesFraction  0.115
		dunesMagn       0
		dunesFreq       1
		dunesFraction   0
		hillsMagn       0
		hillsFreq       1
		hillsFraction   0.0153
		hills2Fraction  0
		riversMagn      16.8
		riversFreq      0
		riversSin       5.81
		riftsMagn       0
		riftsFreq       1.07
		riftsSin        5.9
		eqridgeMagn     0
		eqridgeWidth    0.001
		eqridgeModMagn  0
		eqridgeModFreq  0
		canyonsMagn     0.382
		canyonsFreq     0
		canyonsFraction 0.115
		cracksMagn      0.0763
		cracksFreq      0
		cracksOctaves   1
		craterMagn      6.18
		craterFreq      1.53
		craterDensity   0.191
		craterOctaves   11
		craterRayedFactor 0.687
		volcanoMagn     0.188
		volcanoFreq     0
		volcanoDensity  0.187
		volcanoOctaves  3
		volcanoActivity 0.0198
		volcanoFlows    0.0763
		volcanoRadius   0.151
		volcanoTemp     0
		lavaCoverTidal  0
		lavaCoverSun    0
		lavaCoverYoung  0
		BumpHeight      14.7
		DiffMapAlpha   "Ice"
		SpecBrightWater 0.03
		SpecBrightIce   0.03
		RoughnessWater  0.35
		RoughnessIce    0.45
		SpecularScale   1
		RoughnessBias   0.2
		Hapke           0.5
		SpotBright      2.5
		SpotWidth       0.05
		DayAmbient      0.07
		ModulateColor  (0.219 0.200 0.191)
		TempMapMaxTemp  5.9e+04
	}

	NoOcean         true

	NoClouds        true

	NoLava          true

	NoAtmosphere    true

	Climate
	{
		GlobalWindSpeed  0
	}

	NoAurora        true

	NoRings         true

	NoAccretionDisk true

	NoCometTail     true

	Orbit
	{
		RefPlane        "Equator"
		PeriodDays      3.13996618
		SemiMajorAxisKm 103501.366
		Eccentricity    0.0203225632
		Inclination     -2.7480916
		AscendingNode   9.55788771
		ArgOfPericenter 154.686429
		MeanAnomaly     -51.9801927
	}
}



