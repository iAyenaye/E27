from ui import *
time.sleep(2.5); click(673,550); time.sleep(23); focus(); click(502,356)
for n in '5 Return F1 5 F1 5'.split(): press(n,1.4,.22)
time.sleep(13); press('F2'); press('Down'); press('5',3)
for i in range(8): press('5',3,.22)
time.sleep(9); cap('Kickoff before Pass'); press('5',.2,.24); key('Up',.7); time.sleep(4); cap('Play ~5s'); time.sleep(4); cap('Play ~9s')
press('F2',.4); cap('Paused'); press('Down',.4,.1); cap('Replay highlighted'); press('5',.3,.12); time.sleep(5.8); cap('Replay +6.1s'); save(sys.argv[1])
