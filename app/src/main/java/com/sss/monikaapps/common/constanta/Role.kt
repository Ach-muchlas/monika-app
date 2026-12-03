package com.sss.monikaapps.common.constanta

object Role {
    const val AREA_SALES_MANAGER = 1
    const val SUPERVISOR = 2
    const val COLLECTOR = 23
    const val AUDITOR_FINANCE = 26
    const val AUDITOR_LAP = 27
    const val HEAD_AUDITOR_FINANCE = 53
    const val SALES_COORDINATOR = 60

    val MARKET_MAP_ALLOWED = setOf(
        AREA_SALES_MANAGER,
        SUPERVISOR,
        COLLECTOR,
        AUDITOR_FINANCE,
        AUDITOR_LAP,
        HEAD_AUDITOR_FINANCE,
        SALES_COORDINATOR,
    )

}