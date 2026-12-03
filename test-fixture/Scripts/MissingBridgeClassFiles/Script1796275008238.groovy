import com.kms.katalon.core.util.KeywordUtil

import allure.AllureReportBridge

/*
 * Deletes the bridge's compiled classes mid-test, as a mid-run rebuild of
 * bin/ does. The bridge must still write this test's result and the report;
 * katalon-compat-check.yml checks both. In Katalon Studio, reopen the
 * project afterwards to rebuild bin/.
 */

URL self = AllureReportBridge.class.getResource('AllureReportBridge.class')
assert self != null && self.getProtocol() == 'file' :
    "The bridge's classes aren't loaded from a folder here (${self}), so this test can't run."

File dir = new File(self.toURI()).getParentFile()
int deleted = 0
for (File f : dir.listFiles()) {
    if (f.getName().endsWith('.class') && f.delete()) {
        deleted++
    }
}
assert deleted > 0 : "Couldn't delete any compiled bridge class in ${dir}"

KeywordUtil.logInfo("[Regression] Deleted ${deleted} compiled bridge class file(s) from ${dir}")
